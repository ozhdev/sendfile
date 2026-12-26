package com.ozh.sendfile;

public class ApplicationInfo {
    private final String currentApplicationVersion = "Beta 0.0.1";
    private final String applicationName = "sendfile";
    private final String applicationAuther = "♥️ 航航Max ! ";

    private final static ApplicationInfo afInstance = new ApplicationInfo();
    private ApplicationInfo(){}

    public static ApplicationInfo getApplicionInfo() {return afInstance;}
    public String getCurrentAppVersion() {return this.currentApplicationVersion;}
    public String getAppName() {return this.applicationName;}
    public String getAppAuther() {return this.applicationAuther;}
}

