package org.egworx.core_springboot.core.java8;

import java.util.Arrays;
import java.util.List;
import java.util.function.BiConsumer;
import java.util.function.BiFunction;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

public class FunctionalInterfaces {
	public static void main(String[] args) {
		function();
		System.out.println();
		consumer();
		System.out.println();
		supplier();
		System.out.println();
		predicate();
	}
	
	//--A Function takes two arguments (input and output type) and returns the output.
	public static void function() {
		String string1 = "asdfghjkl";
		String string2 = "zxcvbnm";
		
		System.out.println("//----Examples of Function functional interface.");
		
		//Function: Get string length
		Function<String, Integer> strLength = (s) -> s.length();
		System.out.println("Function: Get string length (" + string1 + "): " + strLength.apply(string1));
		
		//BiFunction: Concatenate 2 strings
		BiFunction<String, String, String> strConcat = (s1, s2) -> s1 + s2;
		System.out.println("BiFunction: Concatenate two strings (" + string1 + ", " + string2 + "): " + strConcat.apply(string1, string2));
	}
	
	//--A Consumer takes only one argument but returns nothing.
	public static void consumer() {
		String string1 = "asdfghjkl";
		
		System.out.println("//----Examples of Consumer functional interface.");
		
		//Consumer: Print list
		List<String> list = Arrays.asList("eeee", "dddd", "cccc", "bbbb", "aaaa");
		Consumer<String> consumer = (str) -> System.out.println(str);
		list.forEach(s -> consumer.accept(s));
		
		//Consumer: Print string
		Consumer<String> strPrint = (s) -> System.out.println("Consumer: Print string: " + s);
		strPrint.accept(string1);
		
		//BiConsumer: Print 2 parameters
		BiConsumer<String, Integer> strPrintx = (s, i) -> System.out.println("BiConsumer: Print string and integer: " + s + "=" + i);
		strPrintx.accept("KEY", 12345);
	}

	//--A Supplier does not take any arguments but returns a value of type T.
	public static void supplier() {
		System.out.println("//----Examples of Supplier functional interface.");
		
		Supplier<Integer> random = () -> (int)(Math.random() * 101);
		for (int i = 0; i < 5; i++) {
			System.out.println(random.get());
		}
		//System.out.println();
		
		Supplier<Double> pi = () -> (Math.PI);
		System.out.println(pi.get());
		//System.out.println();
	}
	
	//--A Predicate takes only one argument and returns a boolean.
	public static void predicate() {
		System.out.println("//----Examples of Predicate functional interface.");
		
		List<Integer> list = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
		Predicate<Integer> predicate = n -> n % 2 == 0;
		for (Integer i: list) {
			if (predicate.test(i)) {
				System.out.println(i);
			}
		}
		System.out.println();
	}
}
