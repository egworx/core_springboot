package org.egworx.core_springboot.core.common;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import static java.util.Map.entry;

public class Common {
	List<Integer> numbersIntList = Arrays.asList(2, 9, 3, 8, 2, 5, 6, 1, 10, 6, 9, 4, 8, 7);
	List<Double> numbersDblList = Arrays.asList(10.0, 9.0, 8.0, 7.0, 6.0, 5.0, 4.0, 3.0, 2.0, 1.0, 0.0);
	List<String> stringsList = Arrays.asList("grapefruit", "banana", "pear", "apple", "orange", "banana", "pear", "cherry", "watermellon", "cherry", "tangerine", "banana", "pineapple");
	List<String> numbersStrList = Arrays.asList("56", "11", "72", "dfgh", "23", "40");
	List<Character> charactersList = Arrays.asList('c', 'k', 'a', 'h', 'b', 'w', 'k', 'd');
	
	int[] numbersIntArray = {6, 9, 2, 5, 4, 7, 3, 8, 10, 9, 3};
	double[] numbersDblArray = {10.0, 9.0, 8.0, 7.0, 6.0, 5.0, 4.0, 3.0, 2.0, 1.0, 0.0};
	String[] stringsArray = {"grapefruit", "apple", "orange", "banana", "pear", "watermellon", "cherry", "tangerine", "pineapple"};
	String[] numbersStrArray = {"56", "11", "72", "dfgh", "23", "40"};
	
	List<TestObject> testObjectList = Arrays.asList(
		new TestObject(1, "Ashley", 37, 555555555, "New York", 5.8, 122.2, 111111111111L),
		new TestObject(2, "Tom", 44, 333333333, "Chicago", 5.11, 171.3, 555555555555L),
		new TestObject(3, "Brendan", 26, 222222222, "Los Angeles", 6.01, 179.2, 333333333333L),
		new TestObject(4, "Tiffany", 37, 666666666, "Boston", 5.9, 139, 777777777777L),
		new TestObject(5, "Nichole", 27, 444444444, "Philadelphia", 5.10, 140.7, 444444444444L),
		new TestObject(6, "Brian", 30, 777777777, "New York", 6.1, 188.8, 999999999999L)
	);
	
	Map<String, String> testImmutableStringsMap = Map.ofEntries(
		entry("Italy", "Rome"),
		entry("France", "Paris"),
		entry("Germany", "Berlin"),
		entry("Belgium", "Brussels"),
		entry("Austria", "Vienna"),
		entry("Denmark", "Copenhagen")
	);
		
	Map<String, String> testMutableStringsMap = new HashMap<String, String>(Map.of(
		"Italy", "Rome",
		"France", "Paris",
		"Germany", "Berlin",
		"Belgium", "Brussels",
		"Austria", "Vienna",
		"Denmark", "Copenhagen"
	));
	
	Map<String, TestObject> testImmutableObjectMap = Map.ofEntries(
		entry("fooo", new TestObject(1, "Ashley", 37, 555555555, "New York", 5.8, 122.2, 444444444444L)),
		entry("booo", new TestObject(2, "Tom", 44, 333333333, "Chicago", 5.11, 171.3, 333333333333L)),
		entry("mooo", new TestObject(3, "Brendan", 26, 222222222, "Baltimore", 6.01, 179.2, 111111111111L)),
		entry("zooo", new TestObject(4, "Tiffany", 37, 666666666, "Boston", 5.9, 139, 22222222222L)),
		entry("pooo", new TestObject(5, "Nichole", 27, 444444444, "Philadelphia", 5.10, 140.7, 555555555555L)),
		entry("gooo", new TestObject(6, "Brian", 30, 777777777, "San Francisco", 6.1, 188.8, 666666666666L))
	);
	
	Map<String, TestObject> testMutableObjectMap = new HashMap<String, TestObject>(Map.of(
		"fooo", new TestObject(1, "Ashley", 37, 555555555, "New York", 5.8, 122.2, 444444444444L),
		"booo", new TestObject(2, "Tom", 44, 333333333, "Chicago", 5.11, 171.3, 333333333333L),
		"mooo", new TestObject(3, "Brendan", 26, 222222222, "Baltimore", 6.01, 179.2, 111111111111L),
		"zooo", new TestObject(4, "Tiffany", 37, 666666666, "Boston", 5.9, 139, 222222222222L),
		"pooo", new TestObject(5, "Nichole", 27, 444444444, "Philadelphia", 5.10, 140.7, 555555555555L),
		"gooo", new TestObject(6, "Brian", 30, 777777777, "San Francisco", 6.1, 188.8, 666666666666L)
	));

	public List<Integer> getNumbersIntList() {
		return numbersIntList;
	}

	public void setNumbersIntList(List<Integer> numbersIntList) {
		this.numbersIntList = numbersIntList;
	}

	public List<Double> getNumbersDblList() {
		return numbersDblList;
	}

	public void setNumbersDblList(List<Double> numbersDblList) {
		this.numbersDblList = numbersDblList;
	}

	public List<String> getStringsList() {
		return stringsList;
	}

	public void setStringsList(List<String> stringsList) {
		this.stringsList = stringsList;
	}

	public List<String> getNumbersStrList() {
		return numbersStrList;
	}

	public void setNumbersStrList(List<String> numbersStrList) {
		this.numbersStrList = numbersStrList;
	}
	
	public List<Character> getCharactersList() {
		return charactersList;
	}

	public void setCharactersList(List<Character> charactersList) {
		this.charactersList = charactersList;
	}

	public int[] getNumbersIntArray() {
		return numbersIntArray;
	}

	public void setNumbersIntArray(int[] numbersIntArray) {
		this.numbersIntArray = numbersIntArray;
	}

	public double[] getNumbersDblArray() {
		return numbersDblArray;
	}

	public void setNumbersDblArray(double[] numbersDblArray) {
		this.numbersDblArray = numbersDblArray;
	}

	public String[] getStringsArray() {
		return stringsArray;
	}

	public void setStringsArray(String[] stringsArray) {
		this.stringsArray = stringsArray;
	}

	public String[] getNumbersStrArray() {
		return numbersStrArray;
	}

	public void setNumbersStrArray(String[] numbersStrArray) {
		this.numbersStrArray = numbersStrArray;
	}

	public List<TestObject> getTestObjectList() {
		return testObjectList;
	}

	public void setTestObjectList(List<TestObject> testObjectList) {
		this.testObjectList = testObjectList;
	}
	
	public Map<String, String> getTestImmutableStringsMap() {
		return testImmutableStringsMap;
	}
	
	public void setTestImmutableStringsMap(Map<String, String> testImmutableStringsMap) {
		this.testImmutableStringsMap = testImmutableStringsMap;
	}
	
	public Map<String, String> getTestMutableStringsMap() {
		return testMutableStringsMap;
	}
	
	public void setTestMutableStringsMap(Map<String, String> testMutableStringsMap) {
		this.testMutableStringsMap = testMutableStringsMap;
	}
	
	public Map<String, TestObject> getTestImmutableObjectMap() {
		return testImmutableObjectMap;
	}
	
	public void setTestImmutableObjectMap(Map<String, TestObject> testImmutableObjectMap) {
		this.testImmutableObjectMap = testImmutableObjectMap;
	}
	
	public Map<String, TestObject> getTestMutableObjectMap() {
		return testMutableObjectMap;
	}
	
	public void setTestMutableObjectMap(Map<String, TestObject> testMutableObjectMap) {
		this.testMutableObjectMap = testMutableObjectMap;
	}
}
