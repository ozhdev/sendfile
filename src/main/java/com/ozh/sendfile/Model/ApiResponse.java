package com.ozh.sendfile.Model;
import org.jetbrains.annotations.NotNull;

public class  ApiResponse {
    
    public static class fetchSbSpeakResponse {
        
        public static class contentData {
            private final String contentText;
            private final int contentLength;

            public contentData(String contentText , int contentLength) {
              this.contentText = contentText;
              this.contentLength = contentLength;  
            }

            public String getContentText() {
                return contentText;
            }

            public int getContentLength() {
                return contentLength;
            }
        }

        private final boolean success;
        private contentData contentData;
        private final String error;

        public fetchSbSpeakResponse(boolean success , 
            contentData contentData , String error) {
                this.success = success;
                this.contentData = contentData;
                this.error = error;
            }
        
        public String getError() {
            return error;
        }

        public contentData getcontentData() {
            return contentData;
        }

        public boolean getSuccess() {
            return success;
        }

        public static fetchSbSpeakResponse faliureFetchSbSpeakResponse(String errorMessage) {
            return new fetchSbSpeakResponse(false, 
                new contentData(null, 0), 
                errorMessage
            );
        }

        public static fetchSbSpeakResponse successFetchSbSpeakResponse(String contentText) {
            return new fetchSbSpeakResponse(true, 
                new contentData(contentText, contentText.length()), 
                null
            );
        }
    }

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
