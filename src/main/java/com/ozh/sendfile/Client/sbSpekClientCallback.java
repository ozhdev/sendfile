package com.ozh.sendfile.Client;

import java.io.IOException;

public interface sbSpekClientCallback {
    void onSuccessFetch(String sbSpekContentText) throws IOException;
    void onFailureFetch(String errorMsgText) throws IOException;
}
