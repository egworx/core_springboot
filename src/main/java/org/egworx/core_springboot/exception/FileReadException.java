package org.egworx.core_springboot.exception;

public class FileReadException extends RuntimeException {
	private static final long serialVersionUID = 1L;
	
	public FileReadException(String message, Throwable cause) {
        super(message, cause);
    }
}
