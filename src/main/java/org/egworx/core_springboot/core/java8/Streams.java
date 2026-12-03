package org.egworx.core_springboot.core.java8;

import static java.util.Map.entry;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.TreeMap;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

import org.egworx.core_springboot.core.common.Common;
import org.egworx.core_springboot.core.common.TestObject;

public class Streams {
    static Consumer<String> header = (message) -> System.out.println(message);
    /*static BiConsumer<String, String> header = (stype, message) -> {
        if (stype.toLowerCase().equals("header")) {
            //System.out.println();
            System.out.println("\n" + message + "\n");
            //System.out.println();
        } else if (stype.toLowerCase().equals("section")) {
            //System.out.println();
            System.out.println("\n" + message);
        }
    };*/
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
    
    static List<Integer> testIntList = new ArrayList<Integer>();
    static List<String> testStrList = new ArrayList<String>();
    static List<Double> testDblList = new ArrayList<Double>();
    
    static Integer testInt = 0;
    static String testStr = "";
    static Double testDbl = 0.0;
    
    static int[] testIntArray;
    static String[] testStrArray;
    static double[] testDblArray;

    static int intSum;
    static int intAverage;
    static int intMin;
    static int intMax;

    static double dblSum;
    static double dblAverage;
    static double dblMin;
    static double dblMax;

    static List<TestObject> testObjectList = common.getTestObjectList();

	public static void main(String[] args) {
        //sum();
        //average();
        //min();
        //max();
        //strings();
        //convert();
        //calculate();
		
		/*opsGetSumOfNitems();
	    opsContainsWithCriteria();
	    opsNitemsWithCriteria();
		opsGetFirstOccurrenceOfItem();
		opsGetNumberOfDuplicates();
		opsGetAllDuplicateItems();
		opsRemoveAllDuplicates();
		opsGetNthItem();*/
		
		//opsGeneral();
		//opsString();
		//opsSort();
		//opsGroupingBy();
		//opsTest();
		print();
	}

	public static void isPalindrome() {
		String string = "qwertytrewq";
		boolean isPalindrome = true;
		
		//Is palindrome (traditional)
		
		char[] chars = string.toCharArray();
		for (int i = 0; i < chars.length; i++) {
			if (chars[i] != chars[chars.length - 1 - i]) {
				System.out.println("IS PALINDROME (TRADITONAL): " + string + "==NO");
				isPalindrome = false;
				break;
			}
		}
		if (isPalindrome == true) {
			System.out.println("IS PALINDROME (TRADITONAL): " + string + "==YES");
		}
		
		//Is palindrome (streams)
		
		isPalindrome = IntStream.range(0, string.length() / 2)
				.allMatch(i -> string.charAt(i) == string.charAt(string.length() - 1 - i));
		System.out.println("IS PALINDROME (STREAMS): " + string + "==" + isPalindrome);
	}

	public static void getFirstDuplicate() {
		String string = "qwertytrewq";
		//char ch = 0;
		Map<Character, Integer> map = new LinkedHashMap<Character, Integer>();
		
		//Get first duplicate in string (traditional)
		
		char[] chars = string.toCharArray();
		for (char c: chars) {
			if (map.containsKey(c)) {
				map.put(c, map.get(c) + 1);
				//ch = c;
				//break;
			} else {
				map.put(c, 1);
			}
		}
		
		System.out.println("FIND FIRST DUPLICATE (TRADITIONAL): ");
	}
	
	public static void print() {
		int[] array = new int[] {1, 2, 3, 4};
		System.out.println("Array: " + array);
		
		Map<String, Integer> map = Map.ofEntries(
				entry("eeee", 4),
				entry("bbbb", 2),
				entry("ffff", 5),
				entry("aaaa", 1),
				entry("cccc", 3));
		System.out.println("Map: " + map);
		
		TestObject testObject = new TestObject(1, "Ashley", 37, 555555555, "New York", 5.8, 122.2, 111111111111L);
		System.out.println("TestObject: " + testObject);
	}
	
	public static void gaps() {
		// Find gaps in string
		
		// Find gaps in array
		
		// Find gaps in list (best when unsorted)
		// If your collection is unsorted and you want a clean, modern Java 8+ solution, you can 
		// convert the collection into a Set for O(1) fast lookups.
		List<Integer> numbers = Arrays.asList(66, 67, 68, 70, 71, 74, 75, 76);

        if (numbers.isEmpty()) return;

        int first = Collections.min(numbers);
        int last = Collections.max(numbers);

        Set<Integer> numberSet = new HashSet<>(numbers);

        List<Integer> missingNumbers = IntStream.rangeClosed(first, last)
                .filter(n -> !numberSet.contains(n))
                .boxed()
                .collect(Collectors.toList());

        System.out.println("Missing numbers: " + missingNumbers); 
        
        // Find gaps in list (best when sorted)
        // Must be sorted beforehand
        List<Integer> sortedNumbers = Arrays.asList(4, 5, 8, 9, 12);
        List<Integer> missingNumbersx = new ArrayList<>();

        for (int i = 0; i < sortedNumbers.size() - 1; i++) {
            int current = sortedNumbers.get(i);
            int next = sortedNumbers.get(i + 1);

            // Fill in the gap between the current and next number
            for (int j = current + 1; j < next; j++) {
                missingNumbersx.add(j);
            }
        }

        System.out.println("Missing numbers: " + missingNumbersx);
        // Output: Missing numbers: [6, 7, 10, 11
		
		// Find gaps in set
		
		// Find gaps in map
	}
	
	public static void difference() {
		// Difference between arrays (primitives)
		int[] array1 = {1, 2, 3, 4, 5};
        int[] array2 = {3, 5, 6};

        // Add elements of array2 to a HashSet for O(1) lookups
        // Why use a HashSet instead of List.contains()? Using a List to check for elements (list.contains()) forces 
        // Java to scan the entire list from scratch for every single element, resulting in extremely poor performance 
        // on large datasets. A HashSet checks for the existence of an item instantly.
        Set<Integer> set2 = new HashSet<>();
        for (int num : array2) {
            set2.add(num);
        }

        int[] result = Arrays.stream(array1)
                             .filter(num -> !set2.contains(num))
                             .toArray();

        System.out.println(Arrays.toString(result));
        
        // Difference between arrays (objects)
        String[] arrayObj1 = {"apple", "banana", "cherry", "date"};
        String[] arrayObj2 = {"banana", "date", "fig"};

        List<String> resultList = new ArrayList<>(Arrays.asList(arrayObj1));
        Set<String> setObj2 = new HashSet<>(Arrays.asList(arrayObj2));

        resultList.removeAll(setObj2);

        String[] resultObj = resultList.toArray(new String[0]);

        System.out.println(Arrays.toString(resultObj));
		
		// Difference between lists (modifies original collection)
        // When using either method with large data sets, ensure the second collection is a HashSet rather than a standard 
        // ArrayList. Checking .contains() on a List takes linear time (O(N)), while checking a HashSet takes constant 
        // time (O(1)). Converting the second collection to a HashSet beforehand can speed up your execution drastically 
        // for larger data pools.
        List<String> list1 = new ArrayList<>(Arrays.asList("A", "B", "C", "D"));
        List<String> list2 = Arrays.asList("B", "D", "E");

        list1.removeAll(list2);

        System.out.println(list1);
        
        // Difference between lists (returns new collection)
        List<String> listx1 = Arrays.asList("A", "B", "C", "D");
        List<String> listx2 = Arrays.asList("B", "D", "E");

        Set<String> setx2 = new HashSet<>(listx2);

        List<String> difference = listx1.stream()
                .filter(element -> !setx2.contains(element))
                .collect(Collectors.toList());

        System.out.println(difference);
		
		// Difference between sets
		
		// Difference between maps (keys - Using Vanilla Java (removeAll))
        Map<String, String> map1 = Map.of("A", "1", "B", "2", "C", "3");
        Map<String, String> map2 = Map.of("B", "20", "D", "40");

        Set<String> keysOnlyInMap1 = new HashSet<>(map1.keySet());
        
        keysOnlyInMap1.removeAll(map2.keySet());

        System.out.println("Keys only in map1: " + keysOnlyInMap1);
        
		// Difference between maps (get keys/values - Using Vanilla Java (removeAll))
        Map<String, String> mapx1 = Map.of("A", "1", "B", "2", "C", "3");
        Map<String, String> mapx2 = Map.of("B", "20", "D", "40");

        Map<String, String> resultx = mapx1.entrySet().stream()
                .filter(entry -> !mapx2.containsKey(entry.getKey()))
                .collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue));

        System.out.println("Entries only in map1: " + resultx);
	}
	
    public static void sum() {
        header.accept("\n" + "//============SUM============" + "\n");

        
        header.accept("//--Get sum of integers in list");
        intSum = numbersIntList.stream().mapToInt(Integer::intValue).sum();
        header.accept("The sum of integers is: " + intSum);
        System.out.println();

        
        header.accept("//--Get sum of integers in list (2nd way)");
        intSum = numbersIntList.stream().collect(Collectors.summingInt(Integer::intValue));
        header.accept("The sum of integers is: " + intSum);
        System.out.println();

        
        header.accept("//--Get sum of object field in list");
        dblSum = testObjectList.stream().mapToDouble(h -> h.getHeight()).sum();
        header.accept("Sum: " + dblSum);
        System.out.println();

        
        header.accept("//--Get doubles greater than 5 in list and calculate sum");
		testDbl = numbersDblList.stream().filter(n -> n >= 5).mapToDouble(Double::doubleValue).sum();
		header.accept("The resulting sum is: " + testDbl);
		System.out.println();        
    }

    public static void average() {
        header.accept("\n" + "//============AVERAGE============" + "\n");

        
        header.accept("//--Get average of object field");
        dblAverage = testObjectList.stream().mapToDouble(w -> w.getWeight()).average().orElse(0.0);
        header.accept("Average: " + dblAverage);
        System.out.println();
        
        
        header.accept("//--Get average of object field (2nd way)");
        dblAverage = testObjectList.stream().mapToDouble(w -> w.getWeight()).average().orElseGet(() -> Math.random());
        header.accept("Average: " + dblAverage);
        System.out.println();
    }

    public static void min() {
        header.accept("\n" + "//============MIN============" + "\n");

        
        header.accept("//--Get min from list");
		intMin = numbersIntList.stream().mapToInt(Integer::intValue).min().getAsInt();
		header.accept("The minimum value is: " + intMin);
        System.out.println();
        
        
        header.accept("//--Get min from list (2nd way)");
		intMin = numbersIntList.stream().min(Integer::compare).get();
		header.accept("The minimum value is: " + intMin);
        System.out.println();
        
        
        header.accept("//--Get min from list (3rd way)");
		intMin = numbersIntList.stream().min((i, j) -> i.compareTo(j)).get();
		header.accept("The minimum value is: " + intMin);
		System.out.println();
    }

    public static void max() {
        header.accept("\n" + "//============MAX============" + "\n");

        
        header.accept("//--Get max from list");
		intMax = numbersIntList.stream().mapToInt(Integer::intValue).max().getAsInt();
		header.accept("The maximum value is: " + intMax);
        System.out.println();
        
        
        header.accept("//--Get max from list (2nd way)");
		intMax = numbersIntList.stream().max(Integer::compare).get();
		header.accept("The maximum value is: " + intMax);
        System.out.println();
        
        
        header.accept("//--Get max from list (3rd way)");
		intMax = numbersIntList.stream().max((i, j) -> i.compareTo(j)).get();
		header.accept("The maximum value is: " + intMax);
		System.out.println();
    }

    public static void strings() {

    }

    public static void convert() {
        header.accept("\n" + "//============CONVERT============" + "\n");

        
        header.accept("//--Convert list of integers to array of integers");
		testIntArray = numbersIntList.stream().mapToInt(n -> n).toArray();
		header.accept("The resulting array is: " + Arrays.toString(testIntArray));
        System.out.println();
		
        
        header.accept("//--Convert list of integers to array of integers (2nd way)");
		testIntArray = numbersIntList.stream().mapToInt(Integer::intValue).toArray();
		header.accept("The resulting array is: " + Arrays.toString(testIntArray));
		System.out.println();

		
        header.accept("//--Convert array of integers to list of integers");
		testIntList = Arrays.stream(testIntArray).boxed().collect(Collectors.toList());
		header.accept("The resulting list is: " + testIntList);
		System.out.println();
		
		
        header.accept("//--Convert list of strings to array of strings");
		testStrArray = stringsList.stream().toArray(String[]::new);
		header.accept("The resulting array is: " + Arrays.toString(testStrArray));
		System.out.println();
		
		
        header.accept("//--Convert array of strings to list of strings");
		testStrList = Arrays.stream(testStrArray).collect(Collectors.toList());
		header.accept("The resulting list is: " + testStrList);
		System.out.println();
    }

    public static void calculate() {
        header.accept("\n" + "//============CALCULATE============" + "\n");

        
        header.accept("//--Get length of strings in list with length greater than 4");
		testIntList = stringsList.stream().filter(s -> s.length() >= 7).map(String::length).collect(Collectors.toList());
		header.accept("The resulting list is: " + testIntList);
		System.out.println();

		
        header.accept("//--Get odd numbers greater than 5 in list and calculate squares");
		testIntList.clear();
		testIntList = numbersIntList.stream().filter(n -> n >= 5).filter(n -> n % 2 != 0).map(n -> n * n).collect(Collectors.toList());
		header.accept("The resulting list is: " + testIntList);
		System.out.println();
    }
    
    public static void opsGeneral() {
    	String testString = "This is a test string.";
    	
    	//Convert int[] to List<Integer>:
    	List<Integer> intList = Arrays.stream(numbersIntArray).boxed().collect(Collectors.toList());
    	System.out.print("\nConvert int[] to List<Integer>: ");
    	intList.forEach(l -> System.out.print(l + " "));
    	
    	//Convert int[] to Map<Integer, Integer>:
    	Map<Integer, Integer> intMap = IntStream.range(0, numbersIntArray.length).boxed().collect(Collectors.toMap(i -> i, i -> i));
    	//intMap.forEach((key, value) -> System.out.println(key + ":" + value));
    	System.out.println("\nConvert int[] to Map<Integer, Integer>: " + intMap);
    	
    	//Convert int[] to List<String>:
    	List<String> strList = Arrays.stream(numbersIntArray).mapToObj(String::valueOf).collect(Collectors.toList());
    	System.out.print("Convert int[] to List<String>: ");
    	strList.forEach(l -> System.out.print(l + " "));
    	
    	//Convert int[] to Map<String, String>:
    	Map<String, String> strMap = IntStream.range(0, numbersIntArray.length).boxed().collect(Collectors.toMap(i -> String.valueOf(i), i -> String.valueOf(i), (ex, rep) -> ex, LinkedHashMap::new));
    	//Map<String, String> strMap = Arrays.stream(numbersIntArray).boxed().collect(Collectors.toMap(i -> String.valueOf(i), i -> String.valueOf(i), (ex, rep) -> ex, LinkedHashMap::new));
    	System.out.println("\nConvert int[] to Map<String, String>: " + strMap);
    	
    	//Convert int[] to Map<Integer, String>:
    	Map<Integer, String> intstrMap = IntStream.range(0, numbersIntArray.length).boxed().collect(Collectors.toMap(i -> i, i -> String.valueOf(i)));
    	System.out.println("Convert int[] to Map<Integer, String>: " + intstrMap);
    	
    	//Convert String to List<Character>:
    	List<Character> charString = testString.chars().mapToObj(c -> (char)c).collect(Collectors.toList());
    	System.out.println("Convert String to List<Character>: " + charString);
    	
    	//Convert String to List<Integer>:
    	List<Integer> intString = testString.chars().boxed().collect(Collectors.toList());
    	System.out.println("Convert String to List<Integer>: " + intString);
    	
    	//Convert String to Map<Character, Character>:
    	Map<Character, Character> charcharMap = testString.chars().mapToObj(c -> (char)c).collect(Collectors.toMap(c -> c, c -> c, (ex, rep) -> ex, LinkedHashMap::new));
    	System.out.println("Convert String to Map<Character, Character>: " + charcharMap);
    }
    
    public static void opsString() {
    	String testString = "This is a test string.";
    	String testString2 = "aqwsderfgtyh juik";
    	String palString = "asdfghhgfdsaj";
    	
    	System.out.print("Get first duplicate character in String: ");
    	Character character = testString.chars()
    			.mapToObj(c -> (char)c)
    			.collect(Collectors.groupingBy(Function.identity(), Collectors.counting()))
    			.entrySet()
    			.stream()
    			.filter(e -> e.getValue() > 1)
    			.map(e -> e.getKey())
    			.sorted(Comparator.reverseOrder())
    			.findFirst()
    			.orElse('_');
    	System.out.println("'" + character + "'");
    	
    	System.out.print("Get all duplicate characters into List: ");
    	List<Character> dupCharList = testString.chars()
    			.mapToObj(c -> (char)c)
    			.collect(Collectors.groupingBy(Function.identity(), Collectors.counting()))
    			.entrySet()
    			.stream()
    			.filter(e -> e.getValue() > 1)
    			.map(e -> e.getKey())
    			.sorted(Comparator.reverseOrder())
    			.collect(Collectors.toList());
    	System.out.println(dupCharList);
    	
    	System.out.print("Convert string to List of characters: ");
    	List<Character> charList = testString2.chars()
    			.mapToObj(c -> (char)c)
    			.collect(Collectors.toList());
    	System.out.println(charList);
    	
    	System.out.print("Reverse String: ");
    	String reversedString = IntStream.range(0, testString2.length())
    			.mapToObj(c -> testString2.charAt(testString2.length() - 1 - c))
    			.map(Object::toString)
    			.collect(Collectors.joining());
    	System.out.println(reversedString);
    	
    	System.out.print("Remove duplicate characters from String: ");
    	String uniqueString = testString.chars()
    			.mapToObj(c -> (char)c)
    			.distinct()
    			.map(Object::toString)
    			.collect(Collectors.joining());
    	System.out.println(uniqueString);
    	
    	System.out.print("Check if String is a palindrome: ");
    	Boolean isPalindrome = IntStream.range(0, palString.length() / 2)
    			.allMatch(i -> palString.charAt(i) == palString.charAt(palString.length() - 1 - i));
    	System.out.println(isPalindrome + " (" + palString + ")");
    	
    	System.out.print("Retrieve every 2 characters from String: ");
    	String everyTwoCharsString = IntStream.range(0, testString.length())
    			.filter(i -> i % 2 != 0)
    			.mapToObj(testString::charAt)
    			.map(Object::toString)
    			.collect(Collectors.joining());
    	System.out.println(everyTwoCharsString + " (" + testString + ")");
    }
    
    public static void opsSort() {
    	Map<String, String> testImmutableStringsMap = common.getTestImmutableStringsMap();
    	Map<String, TestObject> testImmutableObjectMap = common.getTestImmutableObjectMap();
    	List<TestObject> testObjectList = common.getTestObjectList();
    	List<String> stringsList = common.getStringsList();
    	
    	System.out.println("Sort Map by key: ");
    	Map<String, String> sortByKeyMap = testImmutableStringsMap.entrySet().stream()
    			.sorted(Map.Entry.comparingByKey(Comparator.reverseOrder()))
    			.collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue, (oldItem, newItem) -> oldItem, LinkedHashMap::new));
    	sortByKeyMap.forEach((k, v) -> System.out.println(k + ": " + v));
    	
    	System.out.println("Sort Map by value: ");
    	Map<String, String> sortByValueMap = testImmutableStringsMap.entrySet().stream()
    			.sorted(Map.Entry.comparingByValue(Comparator.reverseOrder()))
    			.collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue, (oldItem, newItem) -> oldItem, LinkedHashMap::new));
    	sortByValueMap.forEach((k, v) -> System.out.println(k + ": " + v));
    	
    	System.out.println("Sort Map by value (object): ");
    	Map<String, TestObject> sortByObjectMap = testImmutableObjectMap.entrySet().stream()
    			.sorted(Map.Entry.comparingByValue(Comparator.comparing(TestObject::getSsn, Comparator.reverseOrder())/*.reversed()*/))
    			.collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue, (oldItem, newItem) -> oldItem, LinkedHashMap::new));
    	sortByObjectMap.forEach((k, v) -> System.out.println(k + ": " + v));
    	
    	System.out.println("Sort Map by value (2 first chars of birth place in object): ");
    	Map<String, TestObject> sortByObjectPartMap = testImmutableObjectMap.entrySet().stream()
    			.sorted(Map.Entry.comparingByValue(
    					Comparator.comparing(testObject -> testObject.getBirthPlace().substring(0, 2), Comparator.reverseOrder())))
    			.collect(Collectors.toMap(entry -> entry.getValue().getBirthPlace().substring(0, 2), Map.Entry::getValue, (oldItem, newItem) -> oldItem, LinkedHashMap::new));
    	sortByObjectPartMap.forEach((k, v) -> System.out.println(k + ": " + v));
    	
    	System.out.println("Sort List of String: ");
    	List<String> sortList = stringsList.stream()
    			.sorted()
    			.collect(Collectors.toList());
    	System.out.println(sortList);
    	
    	System.out.println("Sort List of objects (by SSN): ");
    	List<TestObject> sortObjSsnList = testObjectList.stream()
    			.sorted(Comparator.comparing(TestObject::getSsn).reversed())
    			.collect(Collectors.toList());
    	System.out.println(sortObjSsnList);
    	
    	System.out.println("Sort List of objects (by weight): ");
    	List<TestObject> sortObjWeightList = testObjectList.stream()
    			.sorted((w1, w2) -> Double.compare(w1.getWeight(), w2.getWeight()))
    			.collect(Collectors.toList());
    	System.out.println(sortObjWeightList);
    	
    	System.out.println("Sort List of objects (by name): ");
    	List<TestObject> sortObjNameList = testObjectList.stream()
    			.sorted((n1, n2) -> n2.getName().compareTo(n1.getName()))
    			.collect(Collectors.toList());
    	System.out.println(sortObjNameList);
    	
    	System.out.println("Sort List of objects (by name) into Map: ");
    	Map<String, String> sortObjNameMap = testObjectList.stream()
    			.sorted((n1, n2) -> n1.getName().compareTo(n2.getName()))
    			.collect(Collectors.toMap(n1 -> n1.getName(), n2 -> n2.getName(), (oldItem, newItem) -> oldItem, LinkedHashMap::new));
    	sortObjNameMap.forEach((k, v) -> System.out.println(k + ": " + v));
    	
    	System.out.println("Sort List of objects (by place/2 first letters) into Map: ");
    	Map<String, String> sortObjNameLettersMap = testObjectList.stream()
    			.sorted((p1, p2) -> p1.getBirthPlace().substring(0, 2).compareTo(p2.getBirthPlace().substring(0, 2)))
    			.collect(Collectors.toMap(p1 -> p1.getBirthPlace().substring(0, 2), p2 -> p2.getBirthPlace().substring(0, 2), (oldItem, newItem) -> oldItem, LinkedHashMap::new));
    	sortObjNameLettersMap.forEach((k, v) -> System.out.println(k + ": " + v));
    	
    	//Sort String (asc/desc)
    	
    	//Sort array (asc/desc, primitives/objects)
    }
    
    public static void opsGroupingBy() {
    	String testString = "This is a test string.";
    	//String uTestString = "aqwsderfgtyh juik";
    	
    	System.out.println("Group by name initial: ");
    	Map<Character, List<TestObject>> groupByNameInitial = testObjectList.stream()
    			.collect(Collectors.groupingBy(testObject -> testObject.getName().charAt(0)));
    	groupByNameInitial.forEach((k, v) -> System.out.println(k + ": " + v));
    	
    	System.out.println("Group by age greater than 30: ");
    	Map<Integer, List<TestObject>> groupByAgeGreaterThan = testObjectList.stream()
    			.filter(testObject -> testObject.getAge() > 30)
    			.collect(Collectors.groupingBy(TestObject::getAge));
    	groupByAgeGreaterThan.forEach((k, v) -> System.out.println(k + ": " + v));
    	
    	System.out.println("Group by odds and evens: ");
    	Map<String, List<Integer>> groupByOddsEvens = numbersIntList.stream()
    			.sorted(Comparator.reverseOrder())
    			//.distinct()
    			.collect(Collectors.groupingBy(i -> i % 2 == 0 ? "Even" : "Odd", TreeMap::new, Collectors.toList()));
    	groupByOddsEvens.forEach((k, v) -> System.out.println(k + ": " + v));
    	
    	System.out.println("Group by number of each character in String: ");
    	Map<Character, Long> groupByLetterOccurence = testString.chars()
    			.mapToObj(c -> (char)c)
    			//.distinct()
    			.collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
    	groupByLetterOccurence.forEach((k, v) -> System.out.println(k + ": " + v));
    	
    	System.out.println("Group by number of occurrences of each character in String (2-steps starting with above): ");
    	Map<Long, List<Character>> groupByOccurenceLetter = groupByLetterOccurence.keySet().stream()
    			.collect(Collectors.groupingBy(groupByLetterOccurence::get));
    	groupByOccurenceLetter.forEach((k, v) -> System.out.println(k + ": " + v));
    	
    	System.out.print("Return the first occurrence of duplicate character in String: ");
    	Character firstOccurrenceChar = testString.chars() //Returns Stream (IntStream)
    			.mapToObj(ch -> (char)ch) //Returns Stream
    			.collect(Collectors.groupingBy(Function.identity(), Collectors.counting())) //Returns collection
    			.entrySet() //Returns Set of Map.Entry which ...
    			.stream() //...has to be streamed.
    			.filter(entry -> entry.getValue() > 1)
    			.map(entry -> entry.getKey())
    			.sorted(Comparator.reverseOrder())
    			.findFirst()
    			.orElse('_');
    	System.out.println("'" + firstOccurrenceChar + "'");
    	
    	System.out.print("Get all duplicate characters in String: ");
    	List<Character> dupChars = testString.chars()
    			.mapToObj(c -> (char)c)
    			.collect(Collectors.groupingBy(Function.identity(), Collectors.counting()))
    			.entrySet()
    			.stream()
    			.filter(entry -> entry.getValue() > 1)
    			.map(entry -> entry.getKey())
    			.sorted()
    			.collect(Collectors.toList());
    	System.out.println(dupChars);
    }
    
    public static void opsGetSumOfNitems() {
    	
    }
    
    public static void opsContainsWithCriteria() {
    	
    }
    
    public static void opsNitemsWithCriteria() {
    	
    }
    
    public static void opsGetFirstOccurrenceOfItem() {
    	System.out.println("//*******************************************************");
    	System.out.println("//Get nth occurrence of duplicate or else return default.");
		System.out.println("//*******************************************************");
    	
		Set<String> setStr = new HashSet<>();
    	String firstOccurrenceStr = stringsList.stream()
    		.filter(n -> !setStr.add(n))
    		.findFirst()
    		.orElse("NONE");
    	System.out.println("\nFirst occurrence of duplicate (in list of strings): " + firstOccurrenceStr);
    	
    	Set<Character> setChar = new HashSet<>();
    	Character firstOccurrenceChars = charactersList.stream()
			.filter(n -> !setChar.add(n))
			.findFirst()
			.orElseGet(() -> '_');
    	System.out.println("\nFirst occurrence of duplicate (in list of characters): " + firstOccurrenceChars);
    	
    	String string = "weqhvgoalkfdjghw";
    	Set<Integer> set = new HashSet<>();
    	Character firstOccurrenceChar = string.chars()
			.filter(ch -> !set.add(ch))
			.mapToObj(ch -> (char)ch)
			.findFirst()
			.orElseGet(() -> '_');
    	System.out.println("\nFirst occurrence of duplicate (in string): " + firstOccurrenceChar);
    }
    
    public static void opsGetNumberOfDuplicates() {
    	System.out.println();
    	System.out.println("//*************************");
    	System.out.println("//Get number of duplicates.");
    	System.out.println("//*************************");
    		
    	long totalDuplicates = numbersIntList.size() - numbersIntList.stream().distinct().count();
    	System.out.println("\nGet number of duplicates (simplest, best performance): " + totalDuplicates);
    	
    	totalDuplicates = numbersIntList.stream()
		    .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()))
		    .values()
		    .stream()
		    .filter(count -> count > 1)
		    .count();
    	System.out.println("\nGet number of duplicates (groupingBy): " + totalDuplicates);
    }
    
    public static void opsGetAllDuplicateItems() {
    	System.out.println();
    	System.out.println("//************************");
    	System.out.println("//Get all duplicate items.");
    	System.out.println("//************************");
    	
    	List<Integer> duplicates = numbersIntList.stream()
			.collect(Collectors.groupingBy(Function.identity(), Collectors.counting()))
			.entrySet()
			.stream()
			.filter(entry -> entry.getValue() > 1)
			.map(Map.Entry::getKey)
			.collect(Collectors.toList());
    	System.out.println("\nGet all duplicate items: " + duplicates);
    }
    
    public static void opsRemoveAllDuplicates() {
    	System.out.println();
    	System.out.println("//**********************");
    	System.out.println("//Remove all duplicates.");
    	System.out.println("//**********************");
    	
    	Set<Integer> uniqueList = numbersIntList.stream()
			.distinct()
			.collect(Collectors.toSet());
    	System.out.println("\nRemove all duplicates (list of integers): " + uniqueList);
    }
    
    public static void opsGetNthItem() {
    	System.out.println();
    	System.out.println("//*********************");
    	System.out.println("//Get nth largest item.");
    	System.out.println("//*********************");
    	
    	Integer nlargest = numbersIntList.stream()
			.sorted(Comparator.reverseOrder())
			.skip(3 - 1)
			.findFirst()
			.orElse(-1);
    	System.out.println("\nGet 3rd largest item: " + nlargest + " from " + numbersIntList);
    	
    	System.out.println();
    	System.out.println("//**********************");
    	System.out.println("//Get nth smallest item.");
    	System.out.println("//**********************");
    }
    
    public static void opsTest() {
    	String string = "zxcvbnmasdf";
    	String stringRev = "";
    	//string.
    	
    	//List<String> list = List.of("aaaaaa", "dd", "cccc", "bbbbbbbb");
    	List<String> listNum = List.of("789", "34", "4371", "56569223");
    	
    	List<Integer> outList = listNum.stream()
    			.map(Integer::valueOf)
    			.toList();
    	System.out.println("====" + outList);
    	
    	stringRev = IntStream.range(0, string.length())
    			.mapToObj(i -> string.charAt(string.length() - 1 - i))
    			.map(String::valueOf)
    			.collect(Collectors.joining());
    	System.out.println("====" + stringRev);
    }
    
	//*************************************************************
	//**** GET NTH DUPLICATE ITEM IN DATA STRUCTURES & OBJECTS ****
	//*************************************************************
	
	public static void getNthDuplicateItem(String string, int nth) {
		Character character = 0;
		
		character = string.chars()
				.mapToObj(c -> (char)c)
				.collect(Collectors.groupingBy(Function.identity(), Collectors.counting()))
				.entrySet()
				.stream()
				.filter(e -> e.getValue() > 1)
				.map(e -> e.getKey())
				.skip(nth - 1)
				.findFirst()
				.orElse('_');
		
		System.out.println("**** GET NTH DUPLICATE ITEM IN STRING (" + string + ": N=" + nth + "): " + character);
	}
	
	public static void getNthDuplicateItem(List<String> list, int nth) {
		String string = "";
		
		string = list.stream()
				.collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new, Collectors.counting()))
				.entrySet()
				.stream()
				.filter(e -> e.getValue() > 1)
				.map(e -> e.getKey())
				.skip(nth - 1)
				.findFirst()
				.orElse("NONE");
		
		System.out.println("**** GET NTH DUPLICATE ITEM IN LIST (" + list + ": N=" + nth + "): " + string);
	}
	
	public static void getNthDuplicateItem(Character[] array, int nth) {
		Character character = 0;
		
		character = Arrays.stream(array)
				.collect(Collectors.groupingBy(Function.identity(), Collectors.counting()))
				.entrySet()
				.stream()
				.filter(e -> e.getValue() > 1)
				.map(e -> e.getKey())
				.skip(nth - 1)
				.findFirst()
				.orElse('_');
		
		System.out.println("**** GET NTH DUPLICATE ITEM IN ARRAY (" + array.toString() + ": N=" + nth + "): " + character);
	}
	
	public static void getNthDuplicateItem(Map<String, String> map, int nth) {
		String string = "";
		
		string = map.values().stream()
				.collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new, Collectors.counting()))
				.entrySet()
				.stream()
				.filter(e -> e.getValue() > 1)
				.map(e -> e.getKey())
				.skip(nth - 1)
				.findFirst()
				.orElseGet(() -> "NONE");
		
		System.out.println("**** GET NTH DUPLICATE VALUE IN MAP (" + map + ": N=" + nth + "): " + string);
	}
	
	
	//**************************************************************
	//**** GET ALL DUPLICATE ITEMS IN DATA STRUCTURES & OBJECTS ****
	//**************************************************************
	
	public static void getAllDuplicateItems(String string) {
		Map<Character, Long> map = new HashMap<Character, Long>();
		
		map = string.chars()
				.mapToObj(c -> (char)c)
				.collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new, Collectors.counting()))
				.entrySet()
				.stream()
				.filter(e -> e.getValue() > 1)
				.collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue, (ex, rep) -> ex, LinkedHashMap::new));
		
		System.out.println("**** GET ALL DUPLICATE ITEMS IN STRING (" + string + "): " + map);
	}
	
	public static void getAllDuplicateItems(List<String> list) {
		Map<String, Long> map = new HashMap<String, Long>();
		
		map = list.stream()
				.collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new, Collectors.counting()))
				.entrySet()
				.stream()
				.filter(e -> e.getValue() > 1)
				.collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue, (ex, rep) -> ex, LinkedHashMap::new));
		
		System.out.println("**** GET ALL DUPLICATE ITEMS IN LIST (" + list + "): " + map);
	}
	
	public static void getAllDuplicateItems(Character[] array) {
		Map<Character, Long> map = new HashMap<Character, Long>();
		
		map = Arrays.stream(array)
				.collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new, Collectors.counting()))
				.entrySet()
				.stream()
				.filter(e -> e.getValue() > 1)
				.collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue, (ex, rep) -> ex, LinkedHashMap::new));
		
		System.out.println("**** GET ALL DUPLICATE ITEMS IN ARRAY (" + array + "): " + map);
	}
	
	public static void getAllDuplicateItems(Map<String, String> map) {
		Map<String, Long> outmap = new HashMap<String, Long>();
		
		outmap = map.values().stream()
				.collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new, Collectors.counting()))
				.entrySet()
				.stream()
				.filter(e -> e.getValue() > 1)
				.collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue, (ex, rep) -> ex, LinkedHashMap::new));

		System.out.println("**** GET ALL DUPLICATE ITEMS IN MAP (" + map + "): " + outmap);
	}
	
	
	//***********************************************************************
	//**** REMOVE NTH/ALL DUPLICATE ITEMS FROM DATA STRUCTURES & OBJECTS ****
	//***********************************************************************
	
	public static void removeNthDuplicateItems(String string, int nth) {
		Character character = 0;
		
		System.out.println("**** REMOVE NTH DUPLICATE ITEM IN STRING (" + string + ": N=" + nth + "): " + character);
	}
	
	public static void removeNthDuplicateItems(List<String> list, int nth) {
		String string = "";
		
		System.out.println("**** REMOVE NTH DUPLICATE ITEM IN LIST (" + list + ": N=" + nth + "): " + string);
	}
	
	public static void removeNthDuplicateItems(Character[] array, int nth) {
		Character character = 0;
		
		System.out.println("**** REMOVE NTH DUPLICATE ITEM IN ARRAY (" + array.toString() + ": N=" + nth + "): " + character);
	}
	
	public static void removeNthDuplicateItems(Map<String, String> map, int nth) {
		String string = "";
		
		System.out.println("**** GET NTH DUPLICATE VALUE IN MAP (" + map + ": N=" + nth + "): " + string);
	}
	
	//**************************************************
	//**** GET MIN/MAX IN DATA STRUCTURES & OBJECTS ****
	//**************************************************
	
	public static void getMinMaxItem(int[] array) {
		int minmax = Arrays.stream(array)
				.min()
				.orElse(0);
		
		System.out.println("**** GET MIN ITEM IN ARRAY: " + minmax);
		
		minmax = Arrays.stream(array)
				.max()
				.orElse(0);
		
		System.out.println("**** GET MAX ITEM IN ARRAY: " + minmax);
	}
	
	public static void getMinMaxItem(List<TestObject> testObjects) {
		TestObject testObject = testObjects.stream()
				.min(Comparator.comparingLong(TestObject::getBankAccount))
				.orElse(null);
		
		System.out.println("**** GET MIN OF FIELD (bankAccount) IN OBJECT (TestObject): " + testObject);
		
		testObject = testObjects.stream()
				.max(Comparator.comparingLong(TestObject::getBankAccount))
				.orElse(null);
		
		System.out.println("**** GET MAX OF FIELD (bankAccount) IN OBJECT (TestObject): " + testObject);
	}
	
	public static void getMinMaxItem(Map<TestObject, TestObject> map) {
		Optional<TestObject> minMax = map.values().stream()
				.min(Comparator.comparing(TestObject::getBankAccount));
	}
	
	
	//***********************************
	//OPERATIONS (SINGLE VARIABLE RETURN)
	//***********************************
	
	public static void getBoolean() {
		System.out.println("= GET BOOLEAN ===================\n");
		
		//Check if palindrome
		String palindrome = "qwertyytrew";
		
		boolean isPalindrome = IntStream.range(0, palindrome.length() / 2)
				.allMatch(i -> palindrome.charAt(i) == palindrome.charAt(palindrome.length() - 1 - i));
		
		System.out.println("Is String Palindrome: " + palindrome + " = " + isPalindrome);
	}
	
	public static void getNumber() {
		int min = 0;
		int max = 0;
		
		System.out.println("\n= GET MIN/MAX FROM ARRAY ===================\n");
		
		//Get min/max from array
		min = Arrays.stream(numbersIntArray)
				.min()
				.orElse(-1);
		System.out.println("Min of Integer Array: " + Arrays.toString(numbersIntArray) + " = " + min);
		
		max = Arrays.stream(numbersIntArray)
				.max()
				.orElse(-1);
		System.out.println("Max of Integer Array: " + Arrays.toString(numbersIntArray) + " = " + max);
		
		System.out.println("\n= GET MIN/MAX FROM LIST ===================\n");
		
		//Get min/max from List<Integer>
		min = numbersIntList.stream()
				.min(Integer::compare)
				.orElse(-1);
		System.out.println("Min of Integer List (with min(Integer::compare)): " + numbersIntList + " = " + min);
		
		min = numbersIntList.stream()
				.min((i, j) -> i.compareTo(j))
				.orElse(-1);
		System.out.println("Min of Integer List (with min((i, j) -> i.compareTo(j))): " + numbersIntList + " = " + min);
		
		min = numbersIntList.stream()
				.mapToInt(Integer::intValue)
				.min()
				//.getAsInt();
				.orElse(-1);
		System.out.println("Min of Integer List (with mapToInt(Integer::intValue).min()): " + numbersIntList + " = " + min);
		
		min = numbersIntList.stream()
				.reduce(Integer::min)
				.orElse(-1);
		System.out.println("Min of Integer List (with reduce(Integer::min)): " + numbersIntList + " = " + min);
		
		System.out.println();
		
		max = numbersIntList.stream()
				.max(Integer::compare)
				.orElse(-1);
		System.out.println("Max of Integer List (with max(Integer::compare)): " + numbersIntList + " = " + max);
		
		max = numbersIntList.stream()
				.max((i, j) -> i.compareTo(j))
				.orElse(-1);
		System.out.println("Max of Integer List (with max((i, j) -> i.compareTo(j))): " + numbersIntList + " = " + max);
		
		max = numbersIntList.stream()
				.mapToInt(Integer::intValue)
				.max()
				.getAsInt();
		System.out.println("Max of Integer List (with mapToInt(Integer::intValue).max()): " + numbersIntList + " = " + max);
		
		max = numbersIntList.stream()
				.reduce(Integer::max)
				.orElse(-1);
		System.out.println("Max of Integer List (with reduce(Integer::max)): " + numbersIntList + " = " + max);
		
		System.out.println();
		//Get min/max from List<Object>
		
		
		//Get min/max from Map by key
		
		//Get min/max from Map by value
		
		//Get sum/product from array
		
		//Get sum/product from List<Integer>
		
		//Get sum/product from List<Object>
		
		//Get sum/product from Map by key
		
		//Get sum/product from Map by value
		
	}
	
	public static void sumx() {
		int sum = 0;
		
		//Get sum of array (traditional)
		
		for (int n: numbersIntArray) {
			sum += n;
		}
		System.out.println("SUM OF ARRAY (TRADITIONAL): " + Arrays.toString(numbersIntArray) + "==" + sum);
		
		//Get sum of array (streams)
		
		sum = Arrays.stream(numbersIntArray)
				.sum();
		System.out.println("SUM OF ARRAY (STREAMS): " + Arrays.toString(numbersIntArray) + "==" + sum);
		
		//Get sum of list (traditional)
		
		sum = 0;
		for (int n: numbersIntList) {
			sum += n;
		}
		System.out.println("SUM OF LIST (TRADITIONAL): " + numbersIntList + "==" + sum);
		
		//Get sum of list (steams)
		
		sum = numbersIntList.stream()
				.mapToInt(Integer::intValue)
				.sum();
		System.out.println("SUM OF LIST (STREAMS): " + numbersIntList + "==" + sum);
	}
}