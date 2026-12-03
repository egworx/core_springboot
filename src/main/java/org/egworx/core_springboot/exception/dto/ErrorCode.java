package org.egworx.core_springboot.exception.dto;

import org.springframework.http.HttpStatus;

public enum ErrorCode {
	USER_NOT_FOUND("ERR_USR_001", "User not found", HttpStatus.NOT_FOUND),
    PRODUCT_OUT_OF_STOCK("ERR_PRD_002", "Product is out of stock", HttpStatus.CONFLICT),
    INSUFFICIENT_FUNDS("ERR_ACC_003", "Insufficient account balance", HttpStatus.BAD_REQUEST);
    private final String code;
    private final String message;
    private final HttpStatus status;

    ErrorCode(String code, String message, HttpStatus status) {
        this.code = code;
        this.message = message;
        this.status = status;
    }

	public String getCode() {
		return code;
	}

	public String getMessage() {
		return message;
	}

	public HttpStatus getStatus() {
		return status;
	}
}
