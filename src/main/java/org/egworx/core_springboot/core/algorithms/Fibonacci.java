package org.egworx.core_springboot.core.algorithms;

public class Fibonacci {

	public static void main(String[] args) {
		fibonacci(10);
	}

	private static void fibonacci(int limit) {
		int first = 0;
		int second = 1;
		int next = 0;
		
		for (int i = 0; i <= limit; i++) {
			System.out.println(first);
			
			next = first + second;
			first = second;
			second = next;
		}
	}
}
