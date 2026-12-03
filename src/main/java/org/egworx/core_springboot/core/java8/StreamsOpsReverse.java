package org.egworx.core_springboot.core.java8;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import org.egworx.core_springboot.core.common.Common;

public class StreamsOpsReverse {
	public static void main(String[] args) {
		Common common = new Common();
		List<String> stringsList = common.getStringsList();
		
		System.out.println("\n*** reverse(List<String> list) ***");
		reverseList(stringsList);
		System.out.println("\n*** reverse(String string) ***");
		reverseString("asdfghjkl");
	}
	
	public static void reverseList(List<String> list) {
		if (list == null)
	        throw new IllegalArgumentException("Null is not valid input");
		
		List<String> revList = new ArrayList<String>();
		
		
		//1. Reverse the List via SequencedCollection (Java 21+)
		System.out.println("\nUsing streams (Reverse the List via SequencedCollection (Java 21+))");
		System.out.println("ORIGINAL: " + list);
		revList = list.reversed().stream()
				.collect(Collectors.toList()); //ALSO: .toList();
		System.out.println("REVERSED: " + revList);
		
		
		//2. Collect and Reverse via Collectors.collectingAndThen (Java 8+)
		System.out.println("\nUsing streams (Collect and Reverse via Collectors.collectingAndThen (Java 8+))");
		System.out.println("ORIGINAL: " + list);
		revList = list.stream()
				.collect(Collectors.collectingAndThen(
						Collectors.toList(), 
						lst -> { 
							Collections.reverse(lst);
							return lst;
						}));
		System.out.println("REVERSED: " + revList);
		
		
		//3. Stream an Index-Based Range in Reverse (Java 8+)
		System.out.println("\nUsing streams (Stream an Index-Based Range in Reverse (Java 8+))");
		System.out.println("ORIGINAL: " + list);
		int size = list.size();
		revList = IntStream.range(0, size)
				.mapToObj(i -> list.get(size - 1 - i))
				.collect(Collectors.toList());
		System.out.println("REVERSED: " + revList);
	}
	
	
	// REVERSING A STRING
	// ================================================ Comparison Overview ================================================================
	// Method                           | Best Used For                                 | Performance                           | Complexity
	// -------------------------------------------------------------------------------------------------------------------------------------
	// Standard StringBuilder.reverse() | Production applications (Non-stream approach) | Excellent (In-place mutation)         | Minimal
	// Index Mapping (IntStream.range)  | General stream-based string reversal          | Good (Efficient collection)           | Medium
	// Reduce ((s, c) -> c + s)         | Concise, purely functional logic              | Poor (Creates many temporary Strings) | Low
	
	public static void reverseString(String string) {
		if (string == null)
	        throw new IllegalArgumentException("Null is not valid input");
		
		String revString = "";
		StringBuilder sb = new StringBuilder(string);
		
		// Using StringBuilder (most common way)
		System.out.println("\nUsing StringBuilder (most common way)");
		System.out.println("ORIGINAL: " + string);
		revString = sb.reverse().toString();
		System.out.println("REVERSED: " + revString);
		sb = null;
		
		
		// Using loop 1
		System.out.println("\nUsing loop 1");
		System.out.println("ORIGINAL: " + string);
		char[] chars1 = string.toCharArray();
		char tmp;
		for (int i = 0; i < chars1.length / 2; i++) {
			tmp = chars1[i];
			chars1[i] = chars1[chars1.length - 1 - i];
			chars1[chars1.length - 1 - i] = tmp;
		}
		revString = new String(chars1);
		System.out.println("REVERSED: " + revString);
		
		
		// Using loop 2
		System.out.println("\nUsing loop 2");
		System.out.println("ORIGINAL: " + string);
		sb = new StringBuilder(string);
		char[] chars2 = string.toCharArray();
		for (int i = chars2.length -1; i >= 0; i--) {
			sb.append(chars2[i]);
		}
		System.out.println("REVERSED: " + revString);
		
		
		/* This method maps character indices in reverse order from str.length() - 1 down to 0, fetches the 
		character at each index, and joins them together.*/
		System.out.println("\nUsing streams (The Index-Mapping Approach (Most Efficient Stream Option))");
		System.out.println("ORIGINAL: " + string);
		revString = IntStream.range(0, string.length())
				.mapToObj(i -> string.charAt(string.length() - 1 - i))
				.map(Object::toString) //ALSO: String::valueOf
				.collect(Collectors.joining());
		System.out.println("REVERSED: " + revString);
		
		
		/* This approach converts the string into an IntStream of character codes, maps them to strings, and 
		accumulates them using reduce(). By writing (s, c) -> c + s, you prepends each new character to the 
		front, automatically reversing the string.*/
		System.out.println("\nUsing streams (The Reduce/Accumulator Approach)");
		System.out.println("ORIGINAL: " + string);
		revString = string.chars()
                .mapToObj(c -> String.valueOf((char) c))
                .reduce("", (s, c) -> c + s);
		System.out.println("REVERSED: " + revString);
	}
}