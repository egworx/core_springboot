package org.egworx.core_springboot.exception;

//Runtime exception thrown during failed CRUD searches
public class CoreItemNotFoundException extends RuntimeException {
	private static final long serialVersionUID = 1L;
	
	public CoreItemNotFoundException(String message) {
		super(message);
	}
}