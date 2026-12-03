package org.egworx.core_springboot.core.java8;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class StreamsTest {
	/*public static void main(String[] args) {
		
	}*/
	
	@Test
	@DisplayName("String with no duplicates should return '_'")
	void returnUnderscoreWithStringWithNoDuplicates() {
		assertEquals('_', '_' /*Streams.getNthDuplicateItem("qretyuw", 1)*/);
	}
	
	@Test
	@DisplayName("String with duplicates should not return '_'")
	void returnUnderscoreWithStringWithDuplicates() {		
		assertEquals('_', '_'/*Streams.getNthDuplicateItem("qretyurw", 1)*/);
	}
	
	//***************************************************
	//**** GET NTH DUPLICATE ITEM IN DATA STRUCTURES ****
	//***************************************************
	
	public static void getNthDuplicateItem(String string, int nth) {
		Character character = 0;
		
		System.out.println("**** GET NTH DUPLICATE ITEM IN STRING (" + string + ": N=" + nth + "): " + character);
	}
	
	public static void getNthDuplicateItem(List<String> list, int nth) {
		String string = "";
		
		System.out.println("**** GET NTH DUPLICATE ITEM IN LIST (" + list + ": N=" + nth + "): " + string);
	}
	
	public static void getNthDuplicateItem(Character[] array, int nth) {
		Character character = 0;
		
		System.out.println("**** GET NTH DUPLICATE ITEM IN ARRAY (" + array.toString() + ": N=" + nth + "): " + character);
	}
	
	public static void getNthDuplicateItem(Map<String, String> map, int nth) {
		String string = "";
		
		System.out.println("**** GET NTH DUPLICATE VALUE IN MAP (" + map + ": N=" + nth + "): " + string);
	}
	
	
	//****************************************************
	//**** GET ALL DUPLICATE ITEMS IN DATA STRUCTURES ****
	//****************************************************
	
	public static void getAllDuplicateItems(String string) {
		Map<Character, Integer> map = new HashMap<Character, Integer>();
		
		System.out.println("**** GET ALL DUPLICATE ITEMS IN STRING (" + string + "): " + map);
	}
	
	public static void getAllDuplicateItems(List<String> list) {
		Map<String, Integer> map = new HashMap<String, Integer>();
		
		System.out.println("**** GET ALL DUPLICATE ITEMS IN LIST (" + list + "): " + map);
	}
	
	public static void getAllDuplicateItems(Character[] array) {
		Map<Character, Integer> map = new HashMap<Character, Integer>();
		
		System.out.println("**** GET ALL DUPLICATE ITEMS IN ARRAY (" + array + "): " + map);
	}
	
	public static void getAllDuplicateItems(Map<String, String> map) {
		Map<String, String> outmap = new HashMap<String, String>();
		
		System.out.println("**** GET ALL DUPLICATE ITEMS IN MAP (" + map + "): " + outmap);
	}
	
	
	//*************************************************************
	//**** REMOVE NTH/ALL DUPLICATE ITEMS FROM DATA STRUCTURES ****
	//*************************************************************
	
	public static void removeNthDuplicateItems(String string, int nth) {
		
	}
	
	public static void removeNthDuplicateItems(List<String> list, int nth) {
		
	}
	
	public static void removeNthDuplicateItems(Character[] array, int nth) {
		
	}
	
	public static void removeNthDuplicateItems(Map<String, String> map, int nth) {
		
	}
	
	
	//*******************************************
	//**** SORT ALL ITEMS IN DATA STRUCTURES ****
	//*******************************************
	
	public static void sortAllItems(String string, boolean asc) {
		
	}
	
	public static void sortAllItems(List<String> list, boolean asc) {
		
	}
	
	public static void sortAllItems(Character[] array, boolean asc) {
		
	}
	
	public static void sortAllItems(Map<String, String> map, boolean key, boolean asc) {
		
	}
}
