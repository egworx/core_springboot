package org.egworx.core_springboot.core.oop.creational.builder;

import org.egworx.core_springboot.util.PrintJsonUtil;

public class Main {
	public static void main(String[] args) {
		PrintJsonUtil printJsonUtil = new PrintJsonUtil();
		
		// 1. Simple GET request (uses default timeout and empty body)
        HttpRequest getRequest = new HttpRequest.Builder("https://example.com", "GET")
                .addHeader("Accept", "application/json")
                .build();
        printJsonUtil.printJson(getRequest, "pretty");
        

        // 2. Complex POST request with all optional configurations
        HttpRequest postRequest = new HttpRequest.Builder("https://example.com", "POST")
                .addHeader("Authorization", "Bearer token123")
                .addHeader("Content-Type", "application/json")
                .body("{\"itemId\": 42, \"quantity\": 2}")
                .timeoutMs(10000)
                .build();
        printJsonUtil.printJson(postRequest, "pretty");
	}
}