package org.egworx.core_springboot.service;

public class CustomService {
	private final String mode;
	
	public CustomService(String mode) {
		this.mode = mode;
	}
	
	public void sendMessage(String message) {
		System.out.println("SENDING MESSAGE: " + message + ", USING MODE: " + mode);
	}
}