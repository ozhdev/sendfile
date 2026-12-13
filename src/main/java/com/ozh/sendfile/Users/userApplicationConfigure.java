package com.ozh.sendfile.Users;

public class userApplicationConfigure {

    private userApplicationConfigure(){}

    private String applicationNameDir = "sendFileUpload/";
    private String userConfigureSavesPath = "Downloads/" + applicationNameDir;
    private static userApplicationConfigure _userConfigure = new userApplicationConfigure();

    public String getUserConfigureSavesPath() {
        return userConfigureSavesPath;
    }

    public void setUserConfigureSavesPath(String _userConfigureSavesPath) {
        this.userConfigureSavesPath = _userConfigureSavesPath;
    }

    public static userApplicationConfigure getUserConfigure() {
        return _userConfigure;
    }
}
