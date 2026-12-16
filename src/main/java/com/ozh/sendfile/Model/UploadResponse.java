package com.ozh.sendfile.Model;

import org.jetbrains.annotations.NotNull;

import java.time.Instant;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

public class UploadResponse {
    public static final class FileMate {
        private final String field;
        private final String fileName;
        private final long fileSize;

        public FileMate(String _field , String _fileName , long _fileSize) {
            this.field = _field;
            this.fileSize = _fileSize;
            this.fileName = _fileName;
        }

        public long getFileSize() {
            return fileSize;
        }

        public String getFileName() {
            return fileName;
        }

        public String getField() {
            return field;
        }

        @Override
        public boolean equals(Object obj) {
            if (obj == this) return true;
            if (obj == null) return false;
            if (getClass() != obj.getClass()) return false;
            FileMate other = (FileMate) obj;

            return fileSize == other.fileSize
                    && Objects.equals(field , other.field)
                    && Objects.equals(fileName , other.fileName
            );
        }

        @Override
        public int hashCode() {
            return Objects.hash(field , fileName , fileSize);
        }

        @Override
        public String toString() {
            return "FileMeta[field=" + field
                    + ", filename=" + fileName
                    + ", size=" + fileSize + "]";
        }
    }

    private final boolean uploadSuccess;
    private final List<FileMate> uploadFilesList;
    private final String error;
    private final Instant timestamp;

    public UploadResponse(boolean isSuccess , List<FileMate> files , String error) {
        this.uploadSuccess = isSuccess;
        this.uploadFilesList = files;
        this.error = error;
        this.timestamp = Instant.now();
    }

    public Instant getTimestamp() {
        return timestamp;
    }

    public boolean isUploadSuccess() {
        return uploadSuccess;
    }

    public List<FileMate> getUploadFilesList() {
        return uploadFilesList;
    }

    public String getError() {
        return error;
    }

    public static UploadResponse successUploadResponse(List<FileMate> files) {
        return new UploadResponse(true , files , null);
    }

    public static UploadResponse failureUploadResponse(@NotNull String errorMessage) {
        return new UploadResponse(false ,
                Collections.<FileMate>emptyList() ,
                errorMessage
        );
    }


}
