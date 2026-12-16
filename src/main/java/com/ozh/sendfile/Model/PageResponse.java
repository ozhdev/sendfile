package com.ozh.sendfile.Model;

import java.time.Instant;

import org.jetbrains.annotations.NotNull;

public class PageResponse {
	
	 private final String errorMessage;
	 private final String successMessage;
	 private final boolean requestSuccess;
	 private final Instant timeStamap;
	 
	 public PageResponse(boolean isRequestSuccess, 
			 String errorMessage ,
			 	String successMessage
			 ) {
		 this.errorMessage = errorMessage;
		 this.requestSuccess = isRequestSuccess;
		 this.successMessage = successMessage;
		 this.timeStamap = Instant.now();
	 }
	 
	 public String getErrorMessage() {
		return errorMessage;
	}
	 
	 public Instant getTimeStamap() {
		return timeStamap;
	}
	 
	 public boolean isRequestSuccess() {
		return requestSuccess;
	}
	 
	 public static PageResponse ResponseError(String errorMessage) {
		 return new PageResponse(false , errorMessage , null);
	 }
	 
	 public static PageResponse ResponseSuccess(String successMessage) {
		 return new PageResponse(true , null , successMessage);
	 }
}
