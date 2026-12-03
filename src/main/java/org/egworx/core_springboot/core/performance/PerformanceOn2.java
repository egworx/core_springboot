package org.egworx.core_springboot.core.performance;

public class PerformanceOn2 {

	//An algorithm with O(n²) (quadratic) time complexity scales proportionally to the square of the input size (n). If the input size doubles, the number of operations increases fourfold. This behavior typically occurs when you use nested loops that iterate over the same data set.
	public static void main(String[] args) {
		printPairs();
		bubbleSort();
	}

	//The most common way to create an O(n²) performance bottleneck is to use a nested loop where the inner loop runs n times for every iteration of the outer loop.
	public static void printPairs() {
		int[] array = {1, 2, 3, 4}; // n = 4, total operations = 4 * 4 = 16
        
        int n = array.length;
        
        // Outer loop runs n times
        for (int i = 0; i < n; i++) {
            // Inner loop runs n times for EACH outer iteration
            for (int j = 0; j < n; j++) {
                System.out.println("Pair: (" + array[i] + ", " + array[j] + ")"); // O(1) operation
            }
        }
    }
	
	
	//Bubble sort is a classic O(n²) algorithm. It repeatedly steps through the list, compares adjacent elements, and swaps them if they are in the wrong order.
	public static void bubbleSort() {
		int[] array = {64, 34, 25, 12, 22, 11, 90};
        int n = array.length;
        
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                // Compare adjacent elements
                if (array[j] > array[j + 1]) {
                    // Swap elements
                    int temp = array[j];
                    array[j] = array[j + 1];
                    array[j + 1] = temp;
                }
            }
        }
        
        for (int i : array) {
            System.out.print(i + " ");
        }
    }
}
