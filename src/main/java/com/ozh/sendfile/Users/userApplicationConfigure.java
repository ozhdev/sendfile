package com.ozh.sendfile.Users;

import java.nio.file.Path;

public class userApplicationConfigure {

    private userApplicationConfigure(){}
    
    public boolean savesPathconfigured = false;
    public boolean isCustomFetchComputerFileKey = false;

    private static String userHome = Path.of(System.getProperty("user.home")).toString();

    private String sqliteCacaheFileName = "sendfileCacahe.db";
    private String applicationNameDir = "sendFileUpload/";
    private String userConfigureSavesPathDefault = userHome + "/Downloads/" + applicationNameDir;
    private String userConfigureSavesPath = userConfigureSavesPathDefault;
    private static userApplicationConfigure _userConfigure = new userApplicationConfigure();
    private String applicationSQLiteCacahedPathDefault_gnu_linux = "/.local/share/sendfile/cache/";
    private long fetchComputerFileKeyExpiresTTLDefault = 3 * 3600_000L;
    private long fetchComputerFileKeyExpiresTTLCustom  = 0;


    public String getUserConfigureSavesPath() {
        return userConfigureSavesPath;
    }

    public long getFetchComputerFileKeyExpiresTTLDefault() {
        return fetchComputerFileKeyExpiresTTLDefault;
    }

    public long getFetchComputerFileKeyExpiresTTLCustom() {
        return fetchComputerFileKeyExpiresTTLCustom;
    }

    public void setFetchComputerFileKeyExpiresTTLCustom(long fetchComputerFileKeyExpiresTTLCustom) {
        this.fetchComputerFileKeyExpiresTTLCustom = fetchComputerFileKeyExpiresTTLCustom;
    }

    public String getSqliteCacaheFileName() {
        return sqliteCacaheFileName;
    }

    public String getApplicationSQLiteCacahedPathDefault_gnu_linux() {
        return applicationSQLiteCacahedPathDefault_gnu_linux;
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
