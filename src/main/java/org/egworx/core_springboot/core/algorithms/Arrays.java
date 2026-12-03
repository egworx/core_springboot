package org.egworx.core_springboot.core.algorithms;

public class Arrays {

	public static void main(String[] args) {
		sumPairs(new int[] {1,2,3,4,5,6,7,8,9}, 7);
		//getMinMax(new int[] {5,4,6,7,3,9,1,8,2});
	}

	public static void getMinMax(int[] array) {
		int minimum = Integer.MAX_VALUE;
		int maximum = Integer.MIN_VALUE;
		
		//System.out.println(minimum);
		//System.out.println(maximum);
		
		for (int i: array) {
			if (i < minimum) {
				minimum = i;
			} else if (i > maximum) {
				maximum = i;
			}
		}
		
		System.out.println("MIN=" + minimum + " MAX=" + maximum);
	}
	
	public static void sumPairs(int[] array, int sum) {
		int num1 = 0;
		int num2 = 0;
		
		for (int i = 0; i < array.length; i++) {
			num1 = array[i];
			
			for (int j = i + 1; j < array.length; j++) {
				num2 = array[j];
				
				if (num1 + num2 == sum) {
					System.out.println("Num1=" + num1 + " Num2=" + num2);
				}
			}
		}
	}
}