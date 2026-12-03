package org.egworx.core_springboot.core.java8;

import static java.util.Map.entry;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class OpsDatasets {

	public static void main(String[] args) {
		opArray();
		opList();
		opSet();
		opMap();
	}
	
	public static void opArray() {
		// Create array (all possible ways)
		int[] arrayInt = {5, 3, 2, 8, 1, 4, 7, 6, 8};
		String[] arrayStr = {"dddd", "bbbb", "cccc", "eeee", "aaaa"};
		System.out.println("Array of primitives (created with direct initialization; size: " + arrayInt.length + ") = " + Arrays.toString(arrayInt));
		System.out.println("Array of strings (created with direct initialization; size: " + arrayStr.length + ") = " + Arrays.toString(arrayStr));
		System.out.println();
		Arrays.fill(arrayInt, 0);
		Arrays.fill(arrayStr, null);
		System.out.println("Array of primitives (cleared using Arrays.fill(); size: " + arrayInt.length + ") = " + Arrays.toString(arrayInt));
		System.out.println("Array of strings (cleared using Arrays.fill(); size: " + arrayStr.length + ") = " + Arrays.toString(arrayStr));
		System.out.println();
		arrayInt = null;
		arrayStr = null;
		System.out.println("Array of primitives (cleared by assigning to null) = " + Arrays.toString(arrayInt));
		System.out.println("Array of strings (cleared by assigning to null) = " + Arrays.toString(arrayStr));
		System.out.println();
		arrayInt = new int[7];
		arrayStr = new String[8];
		System.out.println("Array of primitives (created with initialization fixed size; size: " + arrayInt.length + ") = " + Arrays.toString(arrayInt));
		System.out.println("Array of strings (created with initialization fixed size; size: " + arrayStr.length + ") = " + Arrays.toString(arrayStr));
		System.out.println();
		Arrays.setAll(arrayInt, i -> i * i);
		Arrays.setAll(arrayStr, i -> "index" + i);
		System.out.println("Array of primitives (filled with Arrays.setAll(); size: " + arrayInt.length + ") = " + Arrays.toString(arrayInt));
		System.out.println("Array of strings (filled with Arrays.setAll(); size: " + arrayStr.length + ") = " + Arrays.toString(arrayStr));
		System.out.println();
		int[] arrayDestInt = Arrays.copyOf(arrayInt, arrayInt.length);
		String[] arrayDestStr = Arrays.copyOf(arrayStr, arrayStr.length);
		System.out.println("Array of primitives copy (created by using Arrays.copyOf(); size: " + arrayDestInt.length + ") = " + Arrays.toString(arrayDestInt));
		System.out.println("Array of strings copy (created by using Arrays.copyOf(); size: " + arrayDestStr.length + ") = " + Arrays.toString(arrayDestStr));
		System.out.println();
		arrayDestInt = null;
		arrayDestStr = null;
		arrayDestInt = arrayInt.clone();
		arrayDestStr = arrayStr.clone();
		System.out.println("Array of primitives copy (created by using .clone(); size: " + arrayDestInt.length + ") = " + Arrays.toString(arrayDestInt));
		System.out.println("Array of strings copy (created by using .clone(); size: " + arrayDestStr.length + ") = " + Arrays.toString(arrayDestStr));
		System.out.println();
		
		// Copy one array to another (all possible ways)
		
		// Create immutable array
		
		// Copy one immutable array to another
	}

	public static void opList() {
		// Create list (all possible ways)
		List<String> list = new ArrayList<String>(5);
		List<String> listCopy = new ArrayList<String>(5);
		list.add("eeee");
		list.add("bbbb");
		list.add("ffff");
		list.add("aaaa");
		list.add("cccc");
		System.out.println("List (created with .add(); size: " + list.size() + ") = " + list);
		list.clear();
		System.out.println("List (cleared; size: " + list.size() + ") = " + list);
		System.out.println();
		list = Stream.of("eeee", "bbbb", "ffff", "aaaa", "cccc")
				.collect(Collectors.toList());
		System.out.println("List (created with stream's Collectors.loList(); size: " + list.size() + ") = " + list);
		list.clear();
		System.out.println("List (cleared; size: " + list.size() + ") = " + list);
		System.out.println();
		list = List.of("eeee", "bbbb", "ffff", "aaaa", "cccc");
		System.out.println("List (created with .of(); size: " + list.size() + ") = " + list);
		//list.clear();
		list = null;
		System.out.println("List CANNOT BE CLEARED (throws UnsupportedOperationException). NULLIFIED instead");
		System.out.println();
		list = Arrays.asList("eeee", "bbbb", "ffff", "aaaa", "cccc");
		System.out.println("List (created with Arrays.asList(); size: " + list.size() + ") = " + list);
		System.out.println();
		
		// **** Copy one list to another (all possible ways) ****
		// Copy to mutable list
		listCopy = new ArrayList<String>(list);
		System.out.println("ListCopy (copied with new ArrayList<>(); size: " + listCopy.size() + ") = " + listCopy);
		listCopy.clear();
		System.out.println("ListCopy (cleared; size: " + listCopy.size() + ") = " + listCopy);
		System.out.println();
		
		// Copy to mutable list
		listCopy.addAll(list);
		System.out.println("ListCopy (copied using .addAll(); size: " + listCopy.size() + ") = " + listCopy);
		listCopy.clear();
		System.out.println("ListCopy (cleared; size: " + listCopy.size() + ") = " + listCopy);
		System.out.println();
		
		// Copy to immutable list
		listCopy = List.copyOf(list);
		System.out.println("ListCopy (copied with .copyOf(); size: " + listCopy.size() + ") = " + listCopy);
		//listCopy.clear();
		listCopy = null;
		System.out.println("ListCopy CANNOT BE CLEARED (throws UnsupportedOperationException). NULLIFIED instead");
		System.out.println();
		
		// Copy to immutable list
		listCopy = Collections.unmodifiableList(list);
		System.out.println("ListCopy (copied with Collections.unmodifiableList(); size: " + listCopy.size() + ") = " + listCopy);
		//listCopy.clear();
		listCopy = null;
		System.out.println("ListCopy CANNOT BE CLEARED (throws UnsupportedOperationException). NULLIFIED instead");
		System.out.println();
		
		// Copy to immutable list
		listCopy = list.stream()
				.collect(Collectors.toUnmodifiableList());
		System.out.println("ListCopy (copied using stream's Collectors.toUnmodifiableList(); size: " + listCopy.size() + ") = " + listCopy);
		//listCopy.clear();
		listCopy = null;
		System.out.println("ListCopy CANNOT BE CLEARED (throws UnsupportedOperationException). NULLIFIED instead");
		System.out.println();
		
		list = null;
		System.out.println();
	}
	
	public static void opSet() {
		// Create set (all possible ways)
		Set<String> set = new HashSet<String>(5);
		Set<String> setCopy = new HashSet<String>(5);
		set.add("eeee");
		set.add("bbbb");
		set.add("ffff");
		set.add("aaaa");
		set.add("cccc");
		System.out.println("Set (created with .add(); size: " + set.size() + ") = " + set);
		set.clear();
		System.out.println("Set (cleared; size: " + set.size() + ") = " + set);
		System.out.println();
		set = Stream.of("eeee", "bbbb", "ffff", "aaaa", "cccc")
				.collect(Collectors.toSet());
		System.out.println("Set (created with stream's Collectors.toSet(); size: " + set.size() + ") = " + set);
		set.clear();
		System.out.println("Set (cleared; size: " + set.size() + ") = " + set);
		System.out.println();
		set = Set.of("eeee", "bbbb", "ffff", "aaaa", "cccc");
		System.out.println("Set (created with .of(); size: " + set.size() + ") = " + set);
		//set.clear();
		//set = null;
		System.out.println("Set CANNOT BE CLEARED (throws UnsupportedOperationException). NULLIFIED instead");
		System.out.println();
		
		// **** Copy one set to another (all possible ways) ****
		// Copy to mutable set
		setCopy = new HashSet<String>(set);
		System.out.println("SetCopy (copied with new HashSet<>(); size: " + setCopy.size() + ") = " + setCopy);
		setCopy.clear();
		System.out.println("SetCopy (cleared; size: " + setCopy.size() + ") = " + setCopy);
		System.out.println();
		
		// Copy to mutable set
		setCopy.addAll(set);
		System.out.println("SetCopy (copied using .addAll(); size: " + setCopy.size() + ") = " + setCopy);
		setCopy.clear();
		System.out.println("SetCopy (cleared; size: " + setCopy.size() + ") = " + setCopy);
		System.out.println();
		
		// Copy to immutable set
		setCopy = Set.copyOf(set);
		System.out.println("SetCopy (copied with .copyOf(); size: " + setCopy.size() + ") = " + setCopy);
		//setCopy.clear();
		setCopy = null;
		System.out.println("SetCopy CANNOT BE CLEARED (throws UnsupportedOperationException). NULLIFIED instead");
		System.out.println();
		
		// Copy to immutable set
		setCopy = Collections.unmodifiableSet(set);
		System.out.println("SetCopy (copied with Collections.unmodifiableSet(); size: " + setCopy.size() + ") = " + setCopy);
		//setCopy.clear();
		setCopy = null;
		System.out.println("SetCopy CANNOT BE CLEARED (throws UnsupportedOperationException). NULLIFIED instead");
		System.out.println();
		
		// Copy to immutable set
		setCopy = set.stream().collect(Collectors.toUnmodifiableSet());
		System.out.println("SetCopy (copied using stream's Collectors.toUnmodifiableSet(); size: " + setCopy.size() + ") = " + setCopy);
		//setCopy.clear();
		setCopy = null;
		System.out.println("SetCopy CANNOT BE CLEARED (throws UnsupportedOperationException). NULLIFIED instead");
		System.out.println();
		
		set = null;
		System.out.println();
	}
	
	public static void opMap() {
		// Create map (all possible ways)
		Map<String, Integer> map = new HashMap<String, Integer>(5);
		Map<String, Integer> mapCopy = new HashMap<String, Integer>(5);
		map.put("eeee", 4);
		map.put("bbbb", 2);
		map.put("ffff", 5);
		map.put("aaaa", 1);
		map.put("cccc", 3);
		System.out.println("Map (created with .put(); size: " + map.size() + ") = " + map);
		map.clear();
		System.out.println("Map (cleared; size: " + map.size() + ") = " + map);
		System.out.println();
		
		map = Map.ofEntries(
				entry("eeee", 4),
				entry("bbbb", 2),
				entry("ffff", 5),
				entry("aaaa", 1),
				entry("cccc", 3));
		System.out.println("Map (created with Map.ofEntries(); size: " + map.size() + ") = " + map);
		//map.clear();
		map = null;
		System.out.println("Map CANNOT BE CLEARED (throws UnsupportedOperationException). NULLIFIED instead");
		System.out.println();
		
		map = Stream.of("eeee", "bbbb", "ffff", "aaaa", "cccc")
				.collect(Collectors.toMap(s -> s, String::length, (s1, s2) -> s1));
		System.out.println("Map (created with stream's Collectors.toMap(); size: " + map.size() + ") = " + map);
		map.clear();
		System.out.println("Map (cleared; size: " + map.size() + ") = " + map);
		System.out.println();
		map = Map.of("eeee", 3, "bbbb", 2, "ffff", 1, "aaaa", 4, "cccc", 5);
		System.out.println("Map (created with .of(); size: " + map.size() + ") = " + map);
		//set.clear();
		//set = null;
		System.out.println("Map CANNOT BE CLEARED (throws UnsupportedOperationException). NULLIFIED instead");
		System.out.println();
		
		// **** Copy one set to another (all possible ways) ****
		// Copy to mutable map
		mapCopy = new HashMap<String, Integer>(map);
		System.out.println("MapCopy (copied with new HashMap<>(); size: " + mapCopy.size() + ") = " + mapCopy);
		mapCopy.clear();
		System.out.println("MapCopy (cleared; size: " + mapCopy.size() + ") = " + mapCopy);
		System.out.println();
		
		// Copy to mutable map
		mapCopy.putAll(map);
		System.out.println("MapCopy (copied using .addAll(); size: " + mapCopy.size() + ") = " + mapCopy);
		mapCopy.clear();
		System.out.println("MapCopy (cleared; size: " + mapCopy.size() + ") = " + mapCopy);
		System.out.println();
		
		// Copy to immutable map
		mapCopy = Map.copyOf(map);
		System.out.println("MapCopy (copied with .copyOf(); size: " + mapCopy.size() + ") = " + mapCopy);
		//mapCopy.clear();
		mapCopy = null;
		System.out.println("MapCopy CANNOT BE CLEARED (throws UnsupportedOperationException). NULLIFIED instead");
		System.out.println();
		
		// Copy to immutable map
		mapCopy = Collections.unmodifiableMap(map);
		System.out.println("MapCopy (copied with Collections.unmodifiableMap(); size: " + mapCopy.size() + ") = " + mapCopy);
		//mapCopy.clear();
		mapCopy = null;
		System.out.println("MapCopy CANNOT BE CLEARED (throws UnsupportedOperationException). NULLIFIED instead");
		System.out.println();
		
		// Copy to immutable map
		List<String> list = new ArrayList<String>(5);
		list.add("eeee");
		list.add("bbbb");
		list.add("ffff");
		list.add("aaaa");
		list.add("cccc");
		mapCopy = list.stream().collect(Collectors.toUnmodifiableMap(Function.identity(), String::length, (ex, rep) -> ex));
		System.out.println("MapCopy (copied using stream's Collectors.toUnmodifiableMap(); size: " + mapCopy.size() + ") = " + mapCopy);
		//mapCopy.clear();
		mapCopy = null;
		System.out.println("MapCopy CANNOT BE CLEARED (throws UnsupportedOperationException). NULLIFIED instead");
		System.out.println();
		
		map = null;
		System.out.println();
	}
}