package com.ozh.sendfile.webServer.server;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import com.sun.net.httpserver.HttpExchange;
import com.ozh.sendfile.leaveAMessage;
import com.ozh.sendfile.leaveAMessageCool;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.io.OutputStream;

@leaveAMessage
public final class JsonResponder {
    private final static Logger systemLogger = LoggerFactory.getLogger(JsonResponder.class);
    public static final ObjectMapper MAPPER = new ObjectMapper()
            .registerModule(new JavaTimeModule())
            .disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);
    private JsonResponder() {}
    @leaveAMessageCool
    public static void sendResponse(HttpExchange exchange , int statusCode ,
    		Object responseBody)
            throws IOException {
        try {
            byte[] JSON = MAPPER.writeValueAsBytes(responseBody);
            exchange.getResponseHeaders().set("Content-Type" , "application/json; charset=utf-8");
            exchange.sendResponseHeaders(statusCode , JSON.length);
            try (OutputStream os = exchange.getResponseBody()){
                os.write(JSON);
            }
        } catch (JsonProcessingException e) {
            e.printStackTrace();
            systemLogger.error("serialize failed| {}" , e.getMessage());
            throw new RuntimeException(e);
        }
    }
}