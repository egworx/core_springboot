package org.egworx.core_springboot.core.algorithms;

//import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public class Sort {
    public static void main(String[] args) {
        System.out.println("SORT STRING");
        System.out.println(sort("Sorting this string is interesting"));
        
        System.out.println("SORT LIST");
        List<String> list = new ArrayList<String>();
        list.add("Norman");
        list.add("Jean");
        list.add("Kevin");
        list.add("William");
        list.add("Erica");
        list.add("Sandy");
        list.add("Peter");
        System.out.println(list + "=" + sort(list, "DESC"));
        
        System.out.println("SORT MAP");
        Map<String, String> map = new LinkedHashMap<String, String>();
		map.put("Key6", "oiu");
		map.put("Key2", "vvd");
		map.put("Key4", "ant");
		map.put("Key3", "sdr");
		map.put("Key5", "cde");
		map.put("Key1", "ert");
        for (Map.Entry<String, String> e: map.entrySet()) {
            System.out.print(e.getKey() + "-" + e.getValue() + " ");
        }
        System.out.println();
        
        Map<String, String> sortedmap = sort(map, "KEY", "DESC");
        for (Map.Entry<String, String> e: sortedmap.entrySet()) {
            System.out.print(e.getKey() + "-" + e.getValue() + " ");
        }
        System.out.println();
    }
    
    public static String sort(String string) {
        char[] chars = string.toCharArray();
        
        System.out.println(chars);
        
        List<Character> list = new LinkedList<Character>();
        
        for (char c: chars) {
            list.add(c);
        }
        
        Collections.sort(list);
        
        string = "";
        for (Character c: list) {
            string += c;
        }
        
        return string;
    }
    
    public static List<String> sort(List<String> list, String dir) {
        Collections.sort(list, new Comparator<String>() {
            public int compare(String s1, String s2) {
                if (dir.equals("ASC")) {
                    return s1.compareTo(s2);
                } else if (dir.equals("DESC")) {
                    return s2.compareTo(s1);
                }
                
                return s1.compareTo(s2);
            }
        });
        
        return list;
    }
    
    public static Map<String, String> sort(Map<String, String> map, String keyvalue, String dir) {
        Map<String, String> output = new LinkedHashMap<String, String>();
        
        if (keyvalue.equals("KEY")) {
            if (dir.equals("ASC")) {
                output = new TreeMap<String, String>(map);
            } else if (dir.equals("DESC")) {
                output = new TreeMap<String, String>(Collections.reverseOrder());
                output.putAll(map);
            }
        } else if (keyvalue.equals("VALUE")) {
            List<Map.Entry<String, String>> list = new ArrayList<Map.Entry<String, String>>(map.entrySet());
            
            Collections.sort(list, new Comparator<Map.Entry<String, String>>() {
                public int compare(Map.Entry<String, String> o1, Map.Entry<String, String> o2) {
                    if (dir.equals("ASC")) {
                        return (o1.getValue()).compareTo(o2.getValue());
                    } else if (dir.equals("DESC")) {
                        return (o2.getValue()).compareTo(o1.getValue());
                    }
                    
                    return (o1.getValue()).compareTo(o2.getValue());
                }
            });
            
            for (Map.Entry<String, String> e: list) {
                output.put(e.getKey(), e.getValue());
            }
        }
        
        return output;
    }
}
