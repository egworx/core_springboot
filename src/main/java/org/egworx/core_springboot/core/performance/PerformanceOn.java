package org.egworx.core_springboot.core.performance;

public class PerformanceOn {

	public static void main(String[] args) {
		//Time Complexity: O(n) because it iterates through the loop up to 'n' times
		System.out.println("Element found at index: " + findElementIndex());
		System.out.println("Maximum value: " + findMax());
	}

	public static int findElementIndex() {
		int[] array = {10, 45, 23, 90, 5, 67};
        int target = 90;
        
        for (int i = 0; i < array.length; i++) {
            if (array[i] == target) {
                return i; // Target found
            }
        }
        return -1; // Target not found
    }
	
	public static int findMax() {
		int[] array = {12, 5, 89, 43, 21};
		
        if (array == null || array.length == 0) {
            throw new IllegalArgumentException("Array must not be empty");
        }

        int max = array[0]; 
        for (int i = 1; i < array.length; i++) {
            if (array[i] > max) {
                max = array[i]; // Update max
            }
        }
        return max;
    }
}
