package com.ozh.sendfile.webServer.server;

import com.ozh.sendfile.webServer.fileWebServerLauncher;
import com.sun.net.httpserver.*;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class fileWebServer {

    private String fileWebServerHOST;
    private int fileWebServerPort;
    private ExecutorService executorService;
    private fileWebServerLauncher.fileWebServerConfig fileWebServerConfig;
    boolean isRunning = false;
    private httpServerManager _httpServerManager = httpServerManager.getHttpServerManager();
    private Logger systemLogger = LoggerFactory.getLogger(fileWebServer.class);

    public static class serverRequestMethod {
    	public static final String METHOD_GET = "GET";
    	public static final String METHOD_POST = "POST";
    }
    
    public void webServerCreate() throws Exception {

        if (isRunning) {
            systemLogger.info("Launcher HttpServer failure| isRunning!");
            return;
        }

        _httpServerManager.createHttpServer(fileWebServerHOST , fileWebServerPort);
        executorService = Executors.newFixedThreadPool(this.fileWebServerConfig.configThreadNumber);
        _httpServerManager.getHttpServer().setExecutor(executorService);
    }

    public fileWebServer addWebServerRoute(@NotNull String routePath ,@NotNull HttpHandler routeHandler) {
        _httpServerManager.getHttpServer()
                .createContext(routePath , routeHandler);
        return this;
    }

    public void printlnLoggerLauncher() {
        systemLogger.info("File web Server launcher success");
        systemLogger.info("HOST: {}" , this.fileWebServerHOST);
        systemLogger.info("PORT: {}" , this.fileWebServerPort);
    }

    public fileWebServer fileWebServerRun() throws Exception {
        try {
            printlnLoggerLauncher();
            isRunning = true;
            _httpServerManager.getHttpServer().start();
        } catch (Exception e) {
            e.printStackTrace();
            systemLogger.error("Launcher failure| {}" , e.getMessage());
            throw new RuntimeException(e);
        }
        return this;
    }

    public fileWebServer closeWebServer() {
        if (_httpServerManager.getHttpServer() != null && isRunning) {
            _httpServerManager.getHttpServer()
                    .stop(this.fileWebServerConfig.configStopWaitTime);
            if (executorService != null) {
                executorService.shutdown();
            }
            isRunning = false;
            _httpServerManager.isInitializeHttpServer = false;
            systemLogger.info("Close WebServer success");
            return this;
        }

        systemLogger.warn("Not launcher failure");
        return this;
    }

    public fileWebServer setFileWebServerHOST(@NotNull String _fileWebServerHOST) {
        this.fileWebServerHOST = _fileWebServerHOST;
        return this;
    }
    public fileWebServer setFileWebServerPORT(int _fileWebServerPort) {
        this.fileWebServerPort = _fileWebServerPort;
        return this;
    }
    public fileWebServer setFileWebServerConfig(@NotNull fileWebServerLauncher.fileWebServerConfig _fileWebServerConfig) {
        this.fileWebServerConfig = _fileWebServerConfig;
        return this;
    }
}
