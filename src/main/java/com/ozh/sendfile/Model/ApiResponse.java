package com.ozh.sendfile.Model;
import org.jetbrains.annotations.NotNull;

public class  ApiResponse {
    
    public static class AppinfoResponse {

        public AppinfoResponse(infoData infodata , boolean success , String error) {
            this.appData = infodata;
            this.success  = success;
            this.error = error;
        }

        public static final class infoData {
            private final String appAuthorName;
            private final String appName;
            private final String appVersion;

            public infoData(String author , String appName , String appVersion) {
                this.appAuthorName = author;
                this.appName = appName;
                this.appVersion = appVersion;
            }

            public String getappAuthorName() {
                return appAuthorName;
            }

            public String getAppName() {
                return appName;
            }

            public String getAppVersion() {
                return appVersion;
            }
            
        }

        private boolean success;
        private final infoData appData;
        private final String error;

        public infoData getAppData() {
            return appData;
        }

        public String getError() {
            return error;
        }

        public boolean getSuccess() {
            return success;
        }

        public static AppinfoResponse failureAppinfoResponse(@NotNull String errorText) {
            return new AppinfoResponse((new infoData("null", "null", "null")), false , errorText);
        } 

        public static AppinfoResponse successAppinfoResponse(@NotNull infoData appInfoData) {
            return new AppinfoResponse(appInfoData, true, null);
        }
    }
}
