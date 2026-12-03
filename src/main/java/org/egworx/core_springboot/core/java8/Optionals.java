package org.egworx.core_springboot.core.java8;

import java.util.List;
import java.util.Optional;
import org.egworx.core_springboot.core.common.*;

public class Optionals {

	public static void main(String[] args) {
		opsGeneral();
	}
	
	private static TestObject getTestObject() {
		return null;//new TestObject("Evan", 49, 123456789, "Athens");
	}
	
	public static void opsGeneral() {
		Common common = new Common();
		Optional<String> optional = null; //Optional.empty();
		List<Integer> list = common.getNumbersIntList();
		String string = "A STRING";
		String outString = "TEST";
		Integer outInteger = 0;
		Integer integer = 34;
		TestObject testObject = new TestObject(33, "Evan", 49, 123456789, "Athens", 5.11, 168.8, 555555555555L);
		TestObject outTestObject = null;
		
		//GET OPTIONAL FROM VALUE
		optional = Optional.of(string);
		optional = Optional.ofNullable(string);
		
		//GET VALUE FROM OPTIONAL
		outString = Optional.ofNullable(string).orElse("NO VALUE");
		System.out.println("Testing orElse: " + outString);
		
		outString = Optional.ofNullable(string).orElseGet(() -> {
													System.out.println("Testing orElseGet with string: " + "NO VALUE");
													return "DEFAULT";
												});
		System.out.println("Testing orElseGet with string: " + outString);
		
		outInteger = Optional.ofNullable(integer).orElseGet(() -> {
													System.out.println("Testing orElseGet with integer: " + "NO VALUE");
													return 0;
												});
		System.out.println("Testing orElseGet with integer: " + outInteger);
		
		optional.ifPresent(n -> System.out.println(n));
		
		optional.ifPresentOrElse(n -> System.out.println(n), () -> System.out.println("Value is absent"));
		
		outString = Optional.ofNullable(testObject).map(TestObject::getBirthPlace).orElse("NO VALUE");
		System.out.println("Testing ofNullable on object: " + outString);
		
		outTestObject = Optional.ofNullable(getTestObject()).orElse(new TestObject(32, "Thomas", 79, 123456789, "Athens", 5.10, 161.2, 444444444444L));
		System.out.println("Testing ofNullable on object 2: " + outTestObject.getName() + "; " + outTestObject.getAge());
		
		outInteger = Optional.ofNullable(3 < list.size() || 3 > list.size() ? list.get(3) : null).orElse(1111);
		System.out.println("Testing out of bounds in list: " + outInteger);
		
		outString = Optional.ofNullable(string).orElseThrow(() -> new IllegalArgumentException("NO VALUE"));
		System.out.println("Testing orElseThrow: " + outString);
		
		outString = optional.map(String::toLowerCase).orElse("STRING ERROR");
		System.out.println("Testing string manipulation (toLowerCase): " + outString);
		
		outString = optional.map(String::toLowerCase).map(s -> s.substring(0, 4)).orElse("NONE!");
		System.out.println("Testing string manipulation (toLowerCase and subString): " + outString);
	}
}