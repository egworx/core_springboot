package org.egworx.core_springboot.core.java8;

import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.egworx.core_springboot.core.common.Common;
import org.egworx.core_springboot.core.common.TestObject;

public class StreamsOps {
	static Common common = new Common();
    
    static List<Integer> numbersIntList = common.getNumbersIntList();
    static List<Double> numbersDblList = common.getNumbersDblList();
    static List<String> stringsList = common.getStringsList();
    static List<String> numbersStrList = common.getNumbersStrList();
    static List<Character> charactersList = common.getCharactersList();
    
    static int[] numbersIntArray = common.getNumbersIntArray();
    static double[] numbersDblArray = common.getNumbersDblArray();
    static String[] stringsArray = common.getStringsArray();
    static String[] numbersStrArray = common.getNumbersStrArray();
    
    static List<TestObject> testObjectList = common.getTestObjectList();
    
	public static void main(String[] args) {
		operateOnList();
	}
	
	public static void operateOnList() {
		// Create a mapping of testId and TestObject object.
		Map<Integer, TestObject> map1 = testObjectList.stream()
				.collect(Collectors.toMap(TestObject::getTestId, testObject -> testObject, (ex, rep) -> rep, LinkedHashMap::new));
		System.out.println(map1);
		
		// Create a mapping of testId and TestObject name.
		Map<Integer, String> map2 = testObjectList.stream()
				.collect(Collectors.toMap(TestObject::getTestId, TestObject::getName));
		System.out.println(map2);
		
		// Group TestObjects by their birthPlace.
		Map<String, List<TestObject>> map3 = testObjectList.stream()
				.collect(Collectors.groupingBy(TestObject::getBirthPlace/*t -> t.getBirthPlace()*/));
		System.out.println(map3);
		
		// Get TestObject with max weight.
		TestObject maxWeightTestObject = testObjectList.stream()
				.max(Comparator.comparing(TestObject::getWeight))
				.get();
		System.out.println(maxWeightTestObject);
		
		// Get max weight from TestObject.
		double maxWeight = testObjectList.stream()
				.max(Comparator.comparingDouble(TestObject::getWeight))
				.map(TestObject::getWeight/*t -> t.getWeight()*/)
				.get();
		System.out.println(maxWeight);
	}
}