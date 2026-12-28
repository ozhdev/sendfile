package com.ozh.sendfile.Users;

import java.nio.file.Path;

public class userApplicationConfigure {

    private userApplicationConfigure(){}
    
    /** Custom state */
    public boolean savesPathconfigured = false;
    public boolean cacheSQLitePathConfigured = false;
    public boolean isCustomFetchComputerFileKey = false;

    /** Default */
    private String sqliteCacaheFileName = "sendfileCacahe.db";
    private String applicationNameDir = "sendFileUpload/";
    private long fetchComputerFileKeyExpiresTTLDefault = 3 * 3600_000L;
    private String applicationSQLiteCachedPathDefault_gnu_linux = "/.local/share/sendfile/cache/";
    private String applicationSQLiteCachedPathDefault_win = "\\AppData\\Local\\sendfile\\cache\\";
    private String userConfigureSavesPathDefault = this.userHome + "/Downloads/" + applicationNameDir;
    
    /**
     * Configure / custom
     */
    private String userConfigureSavesPath = userConfigureSavesPathDefault;
    private static userApplicationConfigure _userConfigure = new userApplicationConfigure();
    private String userConfigureCachePath;
    private long fetchComputerFileKeyExpiresTTLCustom  = 0;
    
    /** UserHome */
    private final String userHome = Path.of(System.getProperty("user.home")).toString();

    /** Getter */

    public String getUserConfigureCachePath() {
        return userConfigureCachePath;
    }

    public String getUserConfigureSavesPath() {
        return userConfigureSavesPath;
    }

    public String getUserhome() {
        return userHome;
    }

    public String getApplicationSQLiteCachedPathDefault_gnu_linux() {
        return applicationSQLiteCachedPathDefault_gnu_linux;
    }

    public String getApplicationSQLiteCachedPathDefault_win() {
        return applicationSQLiteCachedPathDefault_win;
    }

    public long getFetchComputerFileKeyExpiresTTLDefault() {
        return fetchComputerFileKeyExpiresTTLDefault;
    }

    public long getFetchComputerFileKeyExpiresTTLCustom() {
        return fetchComputerFileKeyExpiresTTLCustom;
    }

    public String getSqliteCacaheFileName() {
        return sqliteCacaheFileName;
    }

    /** Setter */

    public void setUserCongiureExpiresTTL(Long expiresTTL) {
        this.fetchComputerFileKeyExpiresTTLCustom = expiresTTL;
    }

    public void setUserConfigureCachePath(String _userConfigureCachePath) {
        this.cacheSQLitePathConfigured = true;
        this.userConfigureCachePath = _userConfigureCachePath;
    }

    public void setUserCongiureSavesPathDefault() {
        this.savesPathconfigured = false;
    	this.userConfigureSavesPath = this.userConfigureSavesPathDefault;
    }

    public void setUserConfigureSavesPath(String _userConfigureSavesPath) {
       this.savesPathconfigured = true;
        this.userConfigureSavesPath = _userConfigureSavesPath;
    }

    /** Instance */

    public static userApplicationConfigure getUserConfigure() {
        return _userConfigure;
    }
}
