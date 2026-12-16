package com.ozh.sendfile.webServer.parser;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.*;
import java.util.regex.*;

public class MultipartParser {

        public static final class UploadedFile {
            public final String field, filename;
            public final Path path;
            public final long size;
            UploadedFile(String field, String filename, Path path, long size) {
                this.field = field; this.filename = filename;
                this.path = path; this.size = size;
            }
            @Override public String toString() {
                return field + "=" + filename + " -> " + path.getFileName() + " (" + size + "B)";
            }
        }

        private final PushbackInputStream in;
        private final String boundary;
        private final byte[] needle;
        private final int carryMax;
        private final Path uploadDir;
        private final long maxFileSize;

        public MultipartParser(InputStream raw, String boundary, Path uploadDir, long maxFileSize) {
            this.boundary = boundary;
            this.needle = ("\r\n--" + boundary).getBytes(StandardCharsets.ISO_8859_1);
            this.carryMax = needle.length - 1;
            this.uploadDir = uploadDir;
            this.maxFileSize = maxFileSize;
            this.in = new PushbackInputStream(new BufferedInputStream(raw, 16 * 1024), 64 * 1024);
        }

        public static String boundaryFromContentType(String contentType) throws IOException {
            if (contentType == null) throw new IOException("缺少 Content-Type");
            int i = contentType.indexOf("boundary=");
            if (i < 0) throw new IOException("Content-Type 中没有 boundary: " + contentType);
            String b = contentType.substring(i + "boundary=".length()).trim();
            if (b.startsWith("\"") && b.endsWith("\"") && b.length() > 1) b = b.substring(1, b.length() - 1);
            int semi = b.indexOf(';');
            if (semi >= 0) b = b.substring(0, semi).trim();
            return b;
        }

        public List<UploadedFile> parse() throws IOException {
            Files.createDirectories(uploadDir);
            List<UploadedFile> result = new ArrayList<>();

            String firstLine = readLine();
            if (firstLine == null || !firstLine.trim().equals("--" + boundary)) {
                throw new IOException("首行不是 --boundary，boundary 不匹配: " + firstLine);
            }

            while (true) {
                String headers = readHeaders();
                String field = extract(headers, "name");
                String filename = extract(headers, "filename");

                OutputStream out = null;
                Path target = null;
                if (filename != null && !filename.isEmpty()) {
                    target = resolveTarget(filename);
                    out = new BufferedOutputStream(new FileOutputStream(target.toFile()), 16 * 1024);
                }

                long written = readBody(out);
                if (out != null) {
                    out.close();
                    result.add(new UploadedFile(field, filename, target, written));
                }

                int b1 = in.read(), b2 = in.read();
                if (b1 == '-' && b2 == '-') break;
                if (b1 == '\r' && b2 == '\n') continue;
                throw new IOException("分隔符后内容异常: b1=" + b1 + " b2=" + b2);
            }
            return result;
        }

        private long readBody(OutputStream out) throws IOException {
            byte[] pending = new byte[64 * 1024];
            int len = 0;
            long written = 0;

            while (true) {
                int n = in.read(pending, len, pending.length - len);
                if (n <= 0) throw new IOException("body 未正常结束（缺少终止 boundary）");
                len += n;

                int idx = indexOf(pending, len, needle);
                if (idx >= 0) {                       // 命中分隔符
                    if (out != null) out.write(pending, 0, idx);
                    written += idx;
                    int remain = len - idx - needle.length;
                    if (remain > 0) in.unread(pending, idx + needle.length, remain); // 剩余字节退回流
                    return written;
                }

                int safe = len - carryMax;            // 未命中：只写「安全」部分
                if (safe > 0) {
                    if (out != null) out.write(pending, 0, safe);
                    written += safe;
                    if (maxFileSize > 0 && written > maxFileSize) {
                        throw new IOException("文件超过大小限制: " + maxFileSize + "B");
                    }
                    System.arraycopy(pending, safe, pending, 0, len - safe);
                    len -= safe;
                }
            }
        }

        private static int indexOf(byte[] data, int len, byte[] pat) {
            int n = len - pat.length + 1;
            outer:
            for (int i = 0; i < n; i++) {
                for (int j = 0; j < pat.length; j++) {
                    if (data[i + j] != pat[j]) continue outer;
                }
                return i;
            }
            return -1;
        }

        private String readLine() throws IOException {
            ByteArrayOutputStream bos = new ByteArrayOutputStream();
            int b;
            while ((b = in.read()) != -1) {
                if (b == '\n') break;
                if (b != '\r') bos.write(b);
            }
            return b == -1 && bos.size() == 0 ? null : bos.toString(StandardCharsets.UTF_8);
        }

        private String readHeaders() throws IOException {
            ByteArrayOutputStream bos = new ByteArrayOutputStream();
            int b, state = 0;
            while ((b = in.read()) != -1) {
                bos.write(b);
                if (b == '\r' && state == 0) state = 1;
                else if (b == '\n' && state == 1) state = 2;
                else if (b == '\r' && state == 2) state = 3;
                else if (b == '\n' && state == 3) break;
                else state = (b == '\r') ? 1 : 0;
            }
            String s = bos.toString(StandardCharsets.UTF_8);
            return s.endsWith("\r\n\r\n") ? s.substring(0, s.length() - 4) : s;
        }

        private static String extract(String headers, String attr) {
            Pattern p = Pattern.compile("(?<!\\w)" + attr + "=\"([^\"]*)\"");
            Matcher m = p.matcher(headers);
            return m.find() ? m.group(1) : null;
        }

        private Path resolveTarget(String rawFilename) {
            String name = rawFilename.replace('\\', '/');
            int slash = name.lastIndexOf('/');
            if (slash >= 0) name = name.substring(slash + 1);
            name = name.replaceAll("[^A-Za-z0-9._\\-\\u4e00-\\u9fa5]", "_");
            if (name.isEmpty() || name.equals(".") || name.equals("..")) name = "unnamed";

            Path target = uploadDir.resolve(name);
            if (Files.exists(target)) {
                target = uploadDir.resolve(UUID.randomUUID().toString().substring(0, 8) + "_" + name);
            }
            return target;
        }
}
