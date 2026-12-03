package org.egworx.core_springboot.core.algorithms;

public class Operations {

	public static void main(String[] args) {
		swapVariables(5, 10);

	}

	public static void swapVariables(int x, int y) {
		x = x + y;
		y = x - y;
		x = x - y;
		
		System.out.println("X=" + x + ", Y=" + y);
	}
}
