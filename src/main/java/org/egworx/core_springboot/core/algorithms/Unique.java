package org.egworx.core_springboot.core.algorithms;

import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;

public class Unique {
    public static void main(String[] args) {
        System.out.println("UNIQUE CHARS IN STRING");
        System.out.println(unique("This a test program to remove duplicate characters from a string."));
        
        /*System.out.println("UNIQUE LIST ITEMS");
        List<String> list = new ArrayList<String>();
        list.add("Norman");
        list.add("Jean");
        list.add("Norman");
        list.add("William");
        list.add("Erica");
        list.add("Jean");
        list.add("Peter");
        System.out.println(list + "=" + unique(list));*/
    }
    
    public static String unique(String string) {
        char[] chars = string.toCharArray();
        String output = "";
        
        List<Character> list = new LinkedList<Character>();
        
        for (char c: chars) list.add(c);
        
        Set<Character> set = new LinkedHashSet<Character>(list);
        for (Character c: set) {
            output += c;
        }
                
        return output;
    }
    
    public static String unique2(String string) {
        String output = "";
        
        return output;
    }
    
    public static LinkedList<String> unique(List<String> list) {
        Set<String> set = new LinkedHashSet<String>(list);
        
        return new LinkedList<String>(set);
    }
}
