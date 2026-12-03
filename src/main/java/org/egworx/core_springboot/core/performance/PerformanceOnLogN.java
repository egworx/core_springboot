package org.egworx.core_springboot.core.performance;

public class PerformanceOnLogN {

	public static void main(String[] args) {
		executeLogLinear(8); // Executes 8 * log2(8) = 8 * 3 = 24 times
	}

	//The simplest way to visualize \(O(n \log n)\) using loops is an outer loop 
			//that runs n times combined with an inner loop that divides or multiplies its 
			//iterator by 2 each step (\(O(\log n)\) performance).
	public static void executeLogLinear(int n) {
        int count = 0;
        
        // Outer loop runs 'n' times -> O(n)
        for (int i = 0; i < n; i++) {
            
            // Inner loop divides j by 2 each step -> O(log n)
            for (int j = n; j > 0; j = j / 2) {
                count++; 
            }
        }
        System.out.println("Total operations for n=" + n + " is " + count);
    }
}
