package org.egworx.core_springboot.core.performance;

public class PerformanceO2N {

	public static void main(String[] args) {
		int n = 10;
        long result = fibonacci(n);
        System.out.println("Fibonacci of " + n + " is: " + result);
	}

	// This method has O(2^n) time complexity. Why It Is \(O(2^n)\): Branching: Each call to fibonacci(n) splits into two more calls: fibonacci(n-1) and fibonacci(n-2).Call Tree: This creates a binary recursion tree with a depth of \(n\).Growth: The number of total operations roughly equals \(2^{n}\), making it extremely slow for large numbers like \(n = 40\) or \(n = 50\).
    public static long fibonacci(int n) {
        // Base cases
        if (n <= 0) {
            return 0;
        }
        if (n == 1) {
            return 1;
        }
        
        // Two recursive calls for each n branch into a binary tree
        return fibonacci(n - 1) + fibonacci(n - 2);
    }
}
