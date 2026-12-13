package com.ozh.sendfile.webServer;

import com.ozh.sendfile.Model.UploadResponse;
import com.ozh.sendfile.webServer.server.JsonResponder;
import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;
import org.jetbrains.annotations.NotNull;
import com.ozh.sendfile.webServer.server.fileWebServer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.ozh.sendfile.leaveAMessage;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import com.ozh.sendfile.Users.userApplicationConfigure;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;
import com.ozh.sendfile.webServer.parser.MultipartParser;

@leaveAMessage
public class fileWebServerLauncher {
    private  String fileWebServerHOST;
    private  int fileWebServerPORT;
    private final fileWebServer _fileWebServer = new fileWebServer();

    public static class fileWebServerConfig {
        public int configThreadNumber = 10;
        public int configStopWaitTime = 1;

        public void setConfigStopWaitTime(int configStopWaitTime) {
            this.configStopWaitTime = configStopWaitTime;
        }

        public void setConfigThreadNumber(int configThreadNumber) {
            this.configThreadNumber = configThreadNumber;
        }
    }

    private fileWebServerConfig webServerConfig;
    private static final Logger systemLogger = LoggerFactory.getLogger(fileWebServerLauncher.class);
    private static final int defaultFileWebServerPort = 8010;
    private static final String defaultFileWebServerHOST = "127.0.0.1";

    public fileWebServerLauncher(@NotNull String _fileWebServerHOST , int _fileWebServerPORT) {
       if (_fileWebServerHOST.isEmpty()) {
           fileWebServerHOST = defaultFileWebServerHOST;
           fileWebServerPORT = defaultFileWebServerPort;
           return;
       }

       fileWebServerHOST = _fileWebServerHOST;
       fileWebServerPORT = _fileWebServerPORT;
    }

    public void setServerConfig(fileWebServerConfig _fileWebServerConfig) {
        webServerConfig = _fileWebServerConfig;
    }

    private void retHtmlResponse(@NotNull String htmlStr , HttpExchange handlerExchange) {
        byte[] htmlResponseBytes = htmlStr.getBytes(StandardCharsets.UTF_8);
        handlerExchange.getResponseHeaders().set("Content-Type" , "text/html; charset=UTF-8");

        try {
            handlerExchange.sendResponseHeaders(200 , htmlResponseBytes.length);
        } catch (IOException e) {
            e.printStackTrace();
            throw new RuntimeException(e);
        }
        try (OutputStream os = handlerExchange.getResponseBody()) {
            os.write(htmlResponseBytes);
        } catch (IOException e) {
            e.printStackTrace();
            systemLogger.error("Response html failure| {}" , e.getMessage());
            throw new RuntimeException(e);
        }
    }

    private String readHtml(String htmlName) throws IOException {
        String pathHeader = "/com/ozh/sendfile/mobileWebPage/";
        String fullPath = pathHeader + htmlName + ".html";
        String notFound404 = "<html> <h1>NotFound 404 '" + fullPath + "' not exists </h1> </html>";


        try (InputStream in = getClass().getResourceAsStream(fullPath)) {
            if (in == null) {
                systemLogger.error("Not fount '{}' " , fullPath);
                return notFound404;
            }

            return new String(in.readAllBytes(), StandardCharsets.UTF_8);
        } catch (RuntimeException e) {
            throw new RuntimeException(e);
        }
    }

@leaveAMessage
    private void setRouteHandler() {
        _fileWebServer.addWebServerRoute("/", new HttpHandler() {
            @Override
            public void handle(HttpExchange exchange) throws IOException {
                retHtmlResponse(readHtml("uploadPage") , exchange);
            }
        });

        _fileWebServer.addWebServerRoute("/sendfile/upload_file", new HttpHandler() {
            @Override
            public void handle(HttpExchange exchange) throws IOException {
                try {
                    if (!"POST".equalsIgnoreCase(exchange.getRequestMethod())) {
                        JsonResponder.sendResponse( exchange , 405 ,
                                UploadResponse.failureUploadResponse("只支持POST请求")
                        );
                        return;
                    }
                    String context = exchange.getRequestHeaders().getFirst("Content-Type");
                    String boundary = MultipartParser.boundaryFromContentType(context);
                    var files = new MultipartParser(
                            exchange.getRequestBody(),
                            boundary,
                            Path.of(userApplicationConfigure.getUserConfigure().getUserConfigureSavesPath()),
                            100000L * 1024 * 1024
                    ).parse();
                    List<UploadResponse.FileMate> mate = new ArrayList<>();
                    for (MultipartParser.UploadedFile f : files) {
                        mate.add(new UploadResponse.FileMate(
                                f.field,
                                f.filename,
                                f.size
                        ));
                    }
                    JsonResponder.sendResponse(exchange , 200 ,
                            UploadResponse.successUploadResponse(mate)
                    );
                    systemLogger.info("Accept files success| {}" , mate.toString());
                } catch (Exception e) {
                    JsonResponder.sendResponse(exchange , 500,
                            UploadResponse.failureUploadResponse(e.getMessage())
                    );
                }
            }
        });
    }

    public void launcherWebServer() throws Exception {
        _fileWebServer.setFileWebServerHOST(fileWebServerHOST)
                .setFileWebServerPORT(fileWebServerPORT)
                .setFileWebServerConfig(webServerConfig).
                webServerCreate();
        setRouteHandler();
        _fileWebServer.fileWebServerRun();
    }

    public void closeWebServer() {
        _fileWebServer.closeWebServer();
    }
}
