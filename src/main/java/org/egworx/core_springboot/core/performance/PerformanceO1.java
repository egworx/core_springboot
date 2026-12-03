package org.egworx.core_springboot.core.performance;

import java.util.HashMap;

public class PerformanceO1 {

	public static void main(String[] args) {
		perfMap();
		
		//Both below are O(1)
		perfMath(4);
		perfMath(2_147_483_646);
		
		//Both below are O(1)
		int[] array = new int[100000];
		perfArray(array, 0);
		perfArray(array, 50000);
	}

	public static void perfMap() {
		HashMap<String, String> userSession = new HashMap<>();
        
        // Inserting data - O(1) average
        userSession.put("user123", "Active");
        userSession.put("user456", "Idle");
        
        // Retrieving data - O(1) average
        // It jumps directly to the entry using the hash of "user123"
        String status = userSession.get("user123");
        
        System.out.println("User Status: " + status);
	}
	
	public static void perfMath(int number) {
        // Modular arithmetic completes in a single CPU operation 
        // and doesn't change based on the magnitude of the number.
        System.out.println(number % 2 == 0);
    }
	
	public static void perfArray(int[] array, int index) {
		System.out.println(array[index]);
	}
}
