package com.ozh.sendfile.Users;

public class userApplicationConfigure {

    private userApplicationConfigure(){}
    
    public boolean savesPathconfigured = false;

    private String applicationNameDir = "sendFileUpload/";
    private String userConfigureSavesPathDefault = "Downloads/" + applicationNameDir;
    private String userConfigureSavesPath = userConfigureSavesPathDefault;
    private static userApplicationConfigure _userConfigure = new userApplicationConfigure();

    public String getUserConfigureSavesPath() {
        return userConfigureSavesPath;
    }
    
    public void setUserCongiureSavesPathDefault() {
    	this.userConfigureSavesPath = this.userConfigureSavesPathDefault;
    }

    public void setUserConfigureSavesPath(String _userConfigureSavesPath) {
        this.userConfigureSavesPath = _userConfigureSavesPath;
    }

    public static userApplicationConfigure getUserConfigure() {
        return _userConfigure;
    }
}
