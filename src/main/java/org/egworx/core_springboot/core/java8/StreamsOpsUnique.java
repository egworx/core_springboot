package org.egworx.core_springboot.core.java8;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import org.egworx.core_springboot.core.common.Common;

public class StreamsOpsUnique {
	public static void main(String[] args) {
		Common common = new Common();
		List<String> stringsList = common.getStringsList();
		String string = "dfdfdfdfdfdfdfdf";
		
		unique(stringsList);
		unique(string);
	}
	
	public static void unique(List<String> list) {
		List<String> uniqueList = new ArrayList<String>();
		
		uniqueList = list.stream()
				.distinct()
				.collect(Collectors.toList());
		System.out.println("REMOVE DUPLICATE ITEMS FROM LIST: " + list + " = " + uniqueList);
	}
	
	public static void unique(String string) {
		String uniqueString = "";
		
		uniqueString = string.chars()
				.mapToObj(c -> (char)c)
				.distinct()
				.map(Object::toString)
				.collect(Collectors.joining());
		System.out.println("REMOVE DUPLICATE CHARACTERS FROM STRING: " + string + " = " + uniqueString);
	}
}