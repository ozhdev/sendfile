package com.ozh.sendfile.webServer.server.URL;

import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;

import com.sun.net.httpserver.HttpExchange;

public class QueryParameter {

    public static final String EMPTY = "";
    private Map<String , String> paramterMap 
        = new HashMap<String , String>();
    private HttpExchange parameterExchange;

    public QueryParameter (HttpExchange httpExchange) {
        this.parameterExchange = httpExchange;
    }

    public QueryParameter parserParameter() {
        String queryURL = this.parameterExchange.getRequestURI().getRawQuery(); 

        if (queryURL.isEmpty() || queryURL == null) {return this;}

        for (String pair: queryURL.split("&")) {
            int index = pair.indexOf("=");
            String queryKEY , queryVALUE;
            if (index < 0) {
                queryKEY = pair;
                queryVALUE = EMPTY;
            } else {
                queryKEY = pair.substring(0 , index);
                queryVALUE = pair.substring(index + 1);
            }

            queryKEY = URLDecoder.decode(queryKEY, StandardCharsets.UTF_8);
            queryVALUE = URLDecoder.decode(queryVALUE, StandardCharsets.UTF_8);
            this.paramterMap.put(queryKEY.trim(), queryVALUE.trim());
        }

        return this;
    }

    public String getParamter(String keyName) {
        String result = paramterMap.get(keyName);
        if (result == null) {
            return EMPTY;
        }
        return result;
    }
}
