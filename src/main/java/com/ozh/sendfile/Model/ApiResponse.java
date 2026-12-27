package com.ozh.sendfile.Model;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.UUID;

import org.jetbrains.annotations.NotNull;

public class  ApiResponse {

    public static String getFormatTime() {
        LocalDateTime localDateTime = LocalDateTime.now();
        return localDateTime.format(DateTimeFormatter.
            ofPattern("yyyy-MM-dd HH:mm:ss")
        );
    }

    public static class generateFetchKeyResponse {

        public static class contentData {

            public contentData(String fetchKey , String time) {
                this.time = time;
                this.fetchKey = fetchKey;
            }

            private final String fetchKey;
            private final String time;

            public String getFetchKey() {
                return fetchKey;
            }

            public String getTime() {
                return time;
            }
        }

        private final boolean success;
        private final String error;
        private final contentData content;
        private final String requestStimemap = getFormatTime();
        private final String requestUUID = UUID.randomUUID().toString();

        public generateFetchKeyResponse(boolean succes , String error , contentData content) {
            this.success = succes;
            this.error = error;
            this.content = content;
        }

        public contentData getContent() {
            return content;
        }

        public String getRequestStimemap() {
            return requestStimemap;
        }

        public String getError() {
            return error;
        }

        public String getRequestUUID() {
            return requestUUID;
        }

        public boolean getSuccess() {
            return success;
        }

        public static generateFetchKeyResponse
            failureGenerateFetchKeyResponse(@NotNull String errorMsg) {
                return new generateFetchKeyResponse(false
                    , errorMsg, new contentData(null, null)
                );
        }

        public static generateFetchKeyResponse
            successGeneraeFetchKeyResponse(@NotNull String key , @NotNull String time) {
                return new generateFetchKeyResponse(true, null, 
                    new contentData(key, time)
                );
            }
    }

    public static class authResponse {

        private final boolean success;
        private final String error;
        private final String requestStimemap = getFormatTime();
        private final String requestUUID = UUID.randomUUID().toString();

        public authResponse(boolean success , String error) {
            this.success = success;
            this.error = error;
        }

        public String getError() {
            return error;
        }
        
        public String getRequeststimemap() {
            return requestStimemap;
        }

        public String getRequestuuid() {
            return requestUUID;
        }

        public boolean getSuccess() {
            return success;
        }

        public static authResponse failureAuthResponse(@NotNull String errorMsg) {
            return new authResponse(false, errorMsg);
        }

        public static authResponse successAuthResponse() {
            return new authResponse(true, null);
        }

    }

    public static class fetchComputerFileResponse {

        public static class ComputerFileMeta {
            private final String fileName;
            private final String fileCreateTime;
            private final int fileSize;

            public ComputerFileMeta(String fileName , 
                String fileCreateTime , int fileSize) {
                    this.fileName = fileName;
                    this.fileCreateTime = fileCreateTime;
                    this.fileSize = fileSize;
            }

            public String getFileName() {
                return fileName;
            }

            public String getFileCreateTime() {
                return fileCreateTime;
            }

            public int getFileSize() {
                return fileSize;
            }
        }

        private final boolean success;
        private List<ComputerFileMeta> computerFileMetas;
        private  final String requestStimemap = getFormatTime();
        private  final String requestUUID = UUID.randomUUID().toString();
        private final String error;

        public String getRequeststimemap() {
            return requestStimemap;
        }

        public String getRequestuuid() {
            return requestUUID;
        }

        public fetchComputerFileResponse(boolean success , 
            List<ComputerFileMeta> computerFileMetas, 
            String errorMsg) {
            
            this.computerFileMetas = computerFileMetas;
            this.success = success;
            this.error = errorMsg;
        }

        public List<ComputerFileMeta> getComputerFileMetas() {
            return computerFileMetas;
        }

        public String getError() {
            return error;
        }

        public boolean getSuccess() {
            return success;
        }

        public static fetchComputerFileResponse failureFetchComputerFileResponse
            (@NotNull String errorMessage) {
                return new fetchComputerFileResponse
                (false, 
                    Collections.<ComputerFileMeta>emptyList(),
                 errorMessage);
            }

        public static fetchComputerFileResponse successFetchComputerFileResponse(
            @NotNull List<ComputerFileMeta> computerFiles
        )  {
            return new fetchComputerFileResponse(
                true, computerFiles, null
            );
        }
    }
    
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
