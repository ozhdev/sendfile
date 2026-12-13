package com.ozh.sendfile.webServer.server;

import com.sun.net.httpserver.HttpServer;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.net.InetSocketAddress;

public class httpServerManager {

    private HttpServer httpServer;
    public boolean isInitializeHttpServer = false;
    private final Logger systemLogger = LoggerFactory.getLogger(httpServerManager.class);
    private static httpServerManager instanceServerManager = new httpServerManager();

    private httpServerManager() {}

    public void createHttpServer(@NotNull String serverHOST , int serverPort) throws Exception {
        if (isInitializeHttpServer) {
            systemLogger.warn("HttpServer initialize exists!");
            return;
        }

        isInitializeHttpServer = true;
        httpServer = HttpServer.create(new InetSocketAddress(serverHOST , serverPort) , 0);
    }

    public HttpServer getHttpServer() {
        if (isInitializeHttpServer) {
            return httpServer;
        }
        try {
            httpServer = HttpServer.create(new InetSocketAddress(8010) , 0);
            return httpServer;
        } catch (IOException e) {
            e.printStackTrace();
            throw new RuntimeException(e);
        }
    }

    public static httpServerManager getHttpServerManager() {
        return instanceServerManager;
    }
}
