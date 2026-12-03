package org.egworx.core_springboot.core.oop.creational.builder;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public class HttpRequest {
	// Final fields ensure the constructed object is immutable
	private final String url;
	private final String method;
	private final Map<String, String> headers;
	private final String body;
	private final int timeoutMs;
	
	// Private constructor forces creation through the Builder
	private HttpRequest(Builder builder) {
		this.url = builder.url;
		this.method = builder.method;
		this.headers = Collections.unmodifiableMap(builder.headers);
		this.body = builder.body;
		this.timeoutMs = builder.timeoutMs;
	}
	
	// Getters
    public String getUrl() { return url; }
    public String getMethod() { return method; }
    public Map<String, String> getHeaders() { return headers; }
    public String getBody() { return body; }
    public int getTimeoutMs() { return timeoutMs; }
	
	// Static inner Builder class
    public static class Builder {
        // Required parameters
        private final String url;
        private final String method;

        // Optional parameters with default values
        private Map<String, String> headers = new HashMap<>();
        private String body = "";
        private int timeoutMs = 5000; 

        public Builder(String url, String method) {
            this.url = url;
            this.method = method;
        }

        public Builder addHeader(String key, String value) {
            this.headers.put(key, value);
            return this; // Returning 'this' allows method chaining
        }

        public Builder body(String body) {
            this.body = body;
            return this;
        }

        public Builder timeoutMs(int timeoutMs) {
            this.timeoutMs = timeoutMs;
            return this;
        }

        public HttpRequest build() {
            // Optional: Add validation logic here before creating the object
            if (url == null || url.isEmpty()) {
                throw new IllegalStateException("URL cannot be empty");
            }
            return new HttpRequest(this);
        }
    }
}
