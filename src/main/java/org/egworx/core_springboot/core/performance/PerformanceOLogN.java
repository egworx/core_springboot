package org.egworx.core_springboot.core.performance;

public class PerformanceOLogN {

	public static void main(String[] args) {
		System.out.println("Element found at index: " + binarySearch());
		logarithmicLoop(10000);
	}

	/**
     * Performs a Binary Search on a sorted array.
     * Time Complexity: O(log n)
     * Space Complexity: O(1)
     */
    public static int binarySearch() {
    	int[] sortedArray = {10, 23, 35, 47, 50, 68, 72, 85, 90, 103}; // Input must be sorted for O(log n) binary search
        int target = 72;
        int low = 0;
        int high = sortedArray.length - 1;

        // The search space is halved on each iteration
        while (low <= high) {
            // Avoid potential integer overflow compared to (low + high) / 2
            int mid = low + (high - low) / 2; 

            if (sortedArray[mid] == target) {
                return mid; // Target found
            } else if (sortedArray[mid] < target) {
                low = mid + 1; // Discard left half
            } else {
                high = mid - 1; // Discard right half
            }
        }
        return -1; // Target not found
    }
    
    public static void logarithmicLoop(int n) {
        int steps = 0;
        // Counter multiplies by 2 each step, reaching 'n' in log2(n) operations
        for (int i = 1; i < n; i = i * 2) {
            steps++;
        }
        System.out.println("Total operations for size " + n + ": " + steps);
    }
}
