package com.ozh.sendfile.Model;

public class userServerInfoData {
    public String userServerHOST = "127.0.0.1";
    public int userServerPORT = 8080;

    public userServerInfoData() {}

    public void setUserServerHOST(String userServerHOST) {
        if (userServerHOST.isEmpty()) {
            this.userServerHOST = "127.0.0.1";
            return;
        }
        this.userServerHOST = userServerHOST;
    }

    public void setUserServerPORT(int userServerPORT) {
        this.userServerPORT = userServerPORT;
    }

    public String getUserServerHOST() {
        return userServerHOST;
    }

    public int getUserServerPORT() {
        return userServerPORT;
    }
}