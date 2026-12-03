package org.egworx.core_springboot.exception.dto;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

// Blueprint for consistent JSON error structures
public class ErrorResponse {
    private LocalDateTime timestamp;
    private int status;
    private String error;
    private String message;
    private String path;
    //private List<FieldError> fieldErrors;
    private Map<String, List<String>> validationErrors;

    public ErrorResponse(int status, String error, String message, String path, Map<String, List<String>> validationErrors) {
        this.timestamp = LocalDateTime.now();
        this.status = status;
        this.error = error;
        this.message = message;
        this.path = path;
        this.validationErrors = validationErrors;
    }
    
    // Nested class for individual field errors
    /*public static class FieldError {
        private String field;
        private String message;
        private Object rejectedValue;

        public FieldError(String field, String message, Object rejectedValue) {
            this.field = field;
            this.message = message;
            this.rejectedValue = rejectedValue;
        }

        public String getField() {
        	return field;
    	}
        
        public String getMessage() {
        	return message;
    	}
        
        public Object getRejectedValue() {
        	return rejectedValue;
    	}
    }*/

	public LocalDateTime getTimestamp() {
		return timestamp;
	}

	public void setTimestamp(LocalDateTime timestamp) {
		this.timestamp = timestamp;
	}

	public int getStatus() {
		return status;
	}

	public void setStatus(int status) {
		this.status = status;
	}

	public String getError() {
		return error;
	}

	public void setError(String error) {
		this.error = error;
	}

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}

	public String getPath() {
		return path;
	}

	public void setPath(String path) {
		this.path = path;
	}

	public Map<String, List<String>> getFieldErrors() {
		return validationErrors;
	}

	public void setFieldErrors(Map<String, List<String>> validationErrors) {
		this.validationErrors = validationErrors;
	}
}
