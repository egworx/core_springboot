package org.egworx.core_springboot.util;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import tools.jackson.databind.ObjectMapper;

@Component
public class PrintJsonUtil {
	private final ObjectMapper objectMapper;
	
	public PrintJsonUtil() {
		this.objectMapper = new ObjectMapper();
	}
	
	// Spring Boot injects the configured ObjectMapper bean automatically. 
	// Use the @Autowired annotation if you also need a no-arg constructor. 
	@Autowired
    public PrintJsonUtil(ObjectMapper objectMapper) {
        this.objectMapper = objectMapper;
    }
    
    /**
     * Prints the object as a compact JSON string.
     * 
     * @param obj	The object to print.
     * @return		The object as a compact json-formatted string.
     */
    public String toJson(Object obj) {
    	String jsonString = objectMapper.writeValueAsString(obj);

        return jsonString;
    }

    /**
     * Prints the object as a formatted (pretty-printed) JSON string.
     * 
     * @param obj	The object to print.
     * @return		The object as a pretty-printer json-formatted string.
     */
    public String toPrettyJson(Object obj) {
    	String jsonString = objectMapper.writerWithDefaultPrettyPrinter().writeValueAsString(obj);

        return jsonString;
    }

    /**
     * Prints the object directly to standard output (useful for quick debugging).
     * 
     * @param obj		The object to print.
     * @param format	The type of printing that we want (simple or pretty).
     * @return			The object as as a json-formatted string.
     */
    public String printJson(Object obj, String format) {
    	String jsonString;
    	
    	if (format.toLowerCase().equals("simple")) {
    		jsonString = toJson(obj);
    	} else if (format.toLowerCase().equals("pretty")) {
    		jsonString = toPrettyJson(obj);
    	} else {
    		jsonString = toJson(obj);
    	}
        
        return jsonString;
    }
}
