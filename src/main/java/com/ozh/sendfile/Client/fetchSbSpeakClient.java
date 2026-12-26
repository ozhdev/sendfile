package com.ozh.sendfile.Client;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import okhttp3.*;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import com.ozh.sendfile.Model.sbSpekData;

import java.io.IOException;

public class fetchSbSpeakClient extends sbSpekData {

    private final OkHttpClient okHttpClient = new OkHttpClient();
    private static final Logger systemLogger = LoggerFactory.getLogger(fetchSbSpeakClient.class);

    private String getResponseError(@NotNull Response serverResponse) {
        int responseStatusCode = serverResponse.code();
        if (responseStatusCode == 404) {
            return "这个网站似乎跑路了,给了我404";
        }
        if (responseStatusCode == 500 || responseStatusCode == 501 || responseStatusCode == 502) {
            return "这个网站好像出了点问题,对方程序员正在修理!";
        }
        if (responseStatusCode == 403 || responseStatusCode == 400) {
            return "不对我们的请求方式有问题! 对方不让我拿骚话了快去我们的Github反馈一下吧!";
        }
        return "好像对面拒绝了我们的获取! 我是无辜的";
    }

    public void fetchSbSpekContent(@NotNull sbSpekClientCallback spekClientCallback) throws IOException {
        Request requestAPI = new Request.Builder()
                .url(this.APIUri + this.APIKey)
                .build();

        okHttpClient.newCall(requestAPI).enqueue(new Callback() {
            @Override
            public void onFailure(@NotNull Call call, @NotNull IOException e) {
                systemLogger.error("Request failed error: {}" , e.getMessage());
                try {
                    spekClientCallback.onFailureFetch(e.getMessage());
                } catch (IOException err) {
                    systemLogger.error(err.getMessage());
                    e.printStackTrace();
                }
            }

            @Override
            public void onResponse(@NotNull Call call, @NotNull Response response) throws IOException {
                String sbSpekText;
                int responseStatusCode = response.code();

                if (responseStatusCode == 204) {
                    spekClientCallback.onFailureFetch("对方是个傻逼，返回了无内容!");
                    return;
                }

                if (responseStatusCode == 200 || responseStatusCode == 201) {
                    try {

                        if (response.body() != null) {
                            String rawResponseJson = response.body().string();
                            ObjectMapper mapper = new ObjectMapper();

                            JsonNode rootNode = mapper.readTree(rawResponseJson);
                            if (rootNode == null || rootNode.get("data").get("content") == null) {
                                spekClientCallback.onFailureFetch("对面那个傻逼给的JSON数据结构不对，没找到骚话内容");
                                systemLogger.error("Json invalid | {}" , rawResponseJson);
                                return;
                            }

                            sbSpekText = rootNode.get("data").get("content").asText();
                            if (!sbSpekText.isEmpty()) {
                                spekClientCallback.onSuccessFetch(sbSpekText);
                                systemLogger.info("Get sbSpek success | {}" , sbSpekText);
                                return;
                            }

                            spekClientCallback.onFailureFetch("妈的对面啥也不给!操");
                            return;
                        }
                        systemLogger.error("Response is Null!");
                        spekClientCallback.onFailureFetch("对面有大病200反空!");
                        return;
                    } catch (Exception e) {
                        systemLogger.error("Json parser error | {}" , e.getMessage());
                        spekClientCallback.onFailureFetch(e.getMessage());
                        throw new RuntimeException(e);
                    }
                }

                String errorMessage = getResponseError(response);
                spekClientCallback.onFailureFetch(errorMessage);
                systemLogger.error("Request failure | ErrorCoed: {}" , response.code());
                return;
            }
        });

    }
}
