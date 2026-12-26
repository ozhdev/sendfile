package com.ozh.sendfile.webServer;

import com.ozh.sendfile.Model.ApiResponse;
import com.ozh.sendfile.Model.PageResponse;
import com.ozh.sendfile.Model.UploadResponse;
import com.ozh.sendfile.Model.ApiResponse.AppinfoResponse;
import com.ozh.sendfile.Model.ApiResponse.fetchSbSpeakResponse;
import com.ozh.sendfile.Model.ApiResponse.AppinfoResponse.infoData;
import com.ozh.sendfile.Model.UploadResponse.FileMate;
import com.ozh.sendfile.webServer.server.JsonResponder;
import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;

import javafx.application.Platform;
import com.ozh.sendfile.ApplicationInfo;

import org.jetbrains.annotations.NotNull;
import com.ozh.sendfile.webServer.server.fileWebServer;
import com.ozh.sendfile.webServer.server.AOP.RouteHandlerProxy;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.ozh.sendfile.Unfinished;
import com.ozh.sendfile.leaveAMessage;
import com.ozh.sendfile.leaveAMessageCool;
import com.ozh.sendfile.Client.fetchSbSpeakClient;
import com.ozh.sendfile.Client.sbSpekClientCallback;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.math.RoundingMode;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import com.ozh.sendfile.Users.userApplicationConfigure;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import com.ozh.sendfile.Controller.AcceptController;
import java.util.stream.Stream;
import com.ozh.sendfile.webServer.parser.MultipartParser;
import com.ozh.sendfile.webServer.routeUtil.RouteMethod;
import com.ozh.sendfile.webServer.routeUtil.RouteMethod.InnerMethod;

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
    private AcceptController acceptControllerPageController;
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
private int cachedFileNumber = 0;
@leaveAMessageCool
private void addAcceptFileToAcceptPage(@NotNull List<FileMate> acceptFileMates) throws Exception {
    AcceptController _acceptControllerInstance = acceptControllerPageController.getAcceptControllerInstance();
    int acceptFileNumber = 0;
    for (FileMate mate: acceptFileMates) {
        if (mate.getFileName().isEmpty() || mate.getFileSize() < 0) {
            break;
        }
     
        acceptFileNumber ++;
        _acceptControllerInstance.addAcceptFileHBOX(mate.getFileName(),
             mate.getFileSize()
        );

        if (acceptFileNumber > 21) {
            _acceptControllerInstance.clearAcceptFileHBOX();
            continue;
        }
    }
    this.cachedFileNumber += acceptFileNumber;
    _acceptControllerInstance.setAcceptFileNumber(this.cachedFileNumber);
}

@leaveAMessage
    private void setRouteHandler() {
        _fileWebServer.addWebServerRoute("/", RouteHandlerProxy.wrap(
            new HttpHandler() {
                @Override 
                @RouteMethod(InnerMethod.GET)
                public void handle(HttpExchange exchange) throws IOException {
                    retHtmlResponse(readHtml("uploadPage") , exchange);
                }
            }
        ));

        _fileWebServer.addWebServerRoute("/sendfile/upload_file", RouteHandlerProxy.wrap(
            new HttpHandler() {
                @Override 
                @RouteMethod(InnerMethod.POST)
                public void handle(HttpExchange exchange) throws IOException {
                    try {
                        String context = exchange.getRequestHeaders().getFirst("Content-Type");
                        String boundary = MultipartParser.boundaryFromContentType(context);
                        var files = new MultipartParser(
                                exchange.getRequestBody(),
                                boundary,
                                Path.of(userApplicationConfigure.getUserConfigure()
                                        .getUserConfigureSavesPath()),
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
                        Platform.runLater( () -> {
                            try {
                                addAcceptFileToAcceptPage(mate);
                            } catch (Exception e) {
                                systemLogger.error("Add acceptfile list failure| {}" , e.getMessage());
                                e.printStackTrace();
                            }
                        });
                        systemLogger.info("Accept files success| {}" , mate.toString());
                        JsonResponder.sendResponse(exchange , 200 ,
                            UploadResponse.successUploadResponse(mate)
                        );

                    } catch (Exception e) {
                        JsonResponder.sendResponse(exchange , 500,
                                UploadResponse.failureUploadResponse(e.getMessage())
                        );
                    }
                }
            })
        );
        
        _fileWebServer.addWebServerRoute("/accept",
        RouteHandlerProxy.wrap(
            new HttpHandler() {
                @Override 
                @RouteMethod(InnerMethod.GET)
                public void handle(HttpExchange exchange) throws IOException {
                    retHtmlResponse(readHtml("acceptPage"), exchange);
                }
            })
        );
        
        _fileWebServer.addWebServerRoute("/api/about", RouteHandlerProxy.wrap(
            new HttpHandler() {
            @Override
            @RouteMethod(InnerMethod.GET)
             public void handle(HttpExchange exchange) throws IOException {
                ApplicationInfo applicationInfo = ApplicationInfo.getApplicionInfo();
                infoData appInfoData = new infoData(
                    applicationInfo.getAppAuther(),
                 applicationInfo.getAppName(), applicationInfo.getCurrentAppVersion()
                );

                JsonResponder.sendResponse(exchange, 200, 
                    AppinfoResponse.successAppinfoResponse(appInfoData)
                );
             };   
            }
        ));

        _fileWebServer.addWebServerRoute("/api/sbspeak_get", RouteHandlerProxy.wrap(
            new HttpHandler() {
                @Override
                @RouteMethod(InnerMethod.GET)
                public void handle(HttpExchange exchange) throws IOException {
                    fetchSbSpeakClient _fetchSbSpeakClient = new fetchSbSpeakClient();
                    _fetchSbSpeakClient.fetchSbSpekContent(new sbSpekClientCallback() {
                        @Override
                        public void onFailureFetch(String errorMsgText) throws IOException {
                            JsonResponder.sendResponse(exchange,
                                 502, fetchSbSpeakResponse.
                                    faliureFetchSbSpeakResponse(errorMsgText)
                                );
                        };
                        @Override
                        public void onSuccessFetch(String sbSpekContentText) throws IOException {
                            JsonResponder.sendResponse(exchange,
                                 200, fetchSbSpeakResponse.
                                    successFetchSbSpeakResponse(sbSpekContentText)
                                );
                        };
                    });  
                };                
            }
        ));

        _fileWebServer.addWebServerRoute("/about", RouteHandlerProxy.wrap(
            new HttpHandler() {
                @Override
                @RouteMethod(InnerMethod.GET)
                public void handle(HttpExchange exchange) throws IOException {
                  retHtmlResponse(readHtml("aboutPage"), exchange); 
                };
            }
        ));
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
