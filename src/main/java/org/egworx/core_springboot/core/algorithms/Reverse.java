package org.egworx.core_springboot.core.algorithms;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class Reverse {
    public static void main(String[] args) {
        System.out.println("REVERSE NUMBER");
        Integer number = 4537852;
        System.out.println(number + "=" + reverse(number));
        
        System.out.println("REVERSE STRING");
        String string = "This is a wonderful test.";
        System.out.println(string + "=" + reverse(string));
        
        System.out.println("REVERSE LIST");
        List<String> list = new ArrayList<String>();
        list.add("Norman");
        list.add("Jean");
        list.add("Kevin");
        list.add("William");
        list.add("Erica");
        list.add("Sandy");
        list.add("Peter");
        System.out.println(list + "=" + reverse(list));
        
        System.out.println("REVERSE MAP");
        Map<String, String> map = new LinkedHashMap<String, String>();
		map.put("Key1", "Value1");
		map.put("Key2", "Value2");
		map.put("Key3", "Value3");
		map.put("Key4", "Value4");
		map.put("Key5", "Value5");
		map.put("Key6", "Value6");
        for (Map.Entry<String, String> e: map.entrySet()) {
            System.out.print(e.getKey() + "-" + e.getValue() + " ");
        }
        System.out.println();
        System.out.println(reverse(map));
    }
    
    public static Integer reverse(Integer number) {
        Integer output = 0;
        Integer remainder = 0;
        
        while (number > 0) {
            remainder = number % 10;
            
            output = (output * 10) + remainder;
            
            number = number / 10;
        }
        
        return output;
    }
    
    public static String reverse(String string) {
        char[] chars = string.toCharArray();
        
        for (int i = 0; i < chars.length / 2; i++) {
            char tmp = chars[i];
            chars[i] = chars[chars.length - 1 - i];
            chars[chars.length - 1 - i] = tmp;
        }
        
        return new String(chars);
    }
    
    public static List<String> reverse(List<String> list) {
        Collections.reverse(list);
        
        return list;
    }
    
    public static Set<String> reverse(Set<String> set) {
        List<String> list = new ArrayList<String>(set);
        
        Collections.sort(list, Collections.reverseOrder());
        
        set = new LinkedHashSet<String>(list);
        
        return set;
    }
    
    public static Map<String, String> reverse(Map<String, String> map) {
        Map<String, String> reverse = new LinkedHashMap<String, String>();
        List<Map.Entry<String, String>> list = new ArrayList<Map.Entry<String, String>>(map.entrySet());
        
        Collections.reverse(list);
        
        for (Map.Entry<String, String> e: list) {
            reverse.put(e.getKey(), e.getValue());
        }
        
        return reverse;
    }
}
