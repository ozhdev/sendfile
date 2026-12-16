package com.ozh.sendfile.Client;

public interface sbSpekClientCallback {
    void onSuccessFetch(String sbSpekContentText);
    void onFailureFetch(String errorMsgText);
}
