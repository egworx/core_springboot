package org.egworx.core_springboot.core.algorithms;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Strings {

	public static void main(String[] args) {
		System.out.println("Result: " + extractNumbers("This is the 11 test for day 5, section 8."));
		//System.out.println(removeDuplicates("aaaabbbbccccddddeeeeffff"));
		//System.out.println(rotatedString("onetwothreefour", "fouronethreetwo"));
		//System.out.println(anagram("arry", "mary"));
		//reverseWordsInSentence("This is a test to reverse all words in a sentence");
	}
	
	public static List<Integer> extractNumbers(String string) {
		List<Integer> ilist = new ArrayList<Integer>();
		String[] array;
		
		string = string.replaceAll("[^0-9]", " ");
		string = string.replaceAll("\\s+", " ");
		
		array = string.split("\\s");
		
		for (String s: array) {
			if (s.trim() != "") {
				ilist.add(Integer.parseInt(s));
			}
		}
		
		return ilist;
	}
	
	public static String removeDuplicates(String string) {
		String unique = "";
		
		if (string == null || string.length() < 2) return string;
		
		char[] chars = string.toCharArray();
		List<Character> list = new ArrayList<Character>();
		for (char c: chars) list.add(c);
		
		Set<Character> set = new HashSet<Character>(list);
		
		for (Character c: set) unique += c;
		
		return unique;
	}
	
	public static boolean rotatedString(String s1, String s2) {
		if (s1.length() != s2.length()) {
			return false;
		}
		
		String tmp = s1 + s1;
		
		if (tmp.indexOf(s2) != -1) {
			return true;
		} else {
			return false;
		}
	}

	public static boolean anagram(String s1, String s2) {
    	if (s1.length() != s2.length()) return false;
    	
    	char[] chars1 = s1.toCharArray();
    	char[] chars2 = s2.toCharArray();
    	
    	Arrays.sort(chars1);
    	Arrays.sort(chars2);
    	
    	return Arrays.equals(chars1, chars2);
    }
	
	public static void reverseWordsInSentence(String sentence) {
		String string = "";
		List<String> list = new ArrayList<String>(Arrays.asList(sentence.split("\\s")));
		
		for (String word: list) {
			string += reverseWord(word) + " ";
		}
		
		System.out.println(string);
	}
	
	public static String reverseWord(String word) {
		char[] chars = word.toCharArray();
		
		for (int i = 0; i < chars.length / 2; i++) {
			char tmp = chars[chars.length - 1 - i];
			chars[chars.length - 1 - i] = chars[i];
			chars[i] = tmp;
		}
		
		return new String(chars);
	}
}
