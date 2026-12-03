package org.egworx.core_springboot.core.algorithms;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Minmax {
    public static void main(String[] args) {
        String keyvalue = "";
        String minmax = "";
        int[] intarray = new int[] {1, 4, 12, 6, 4};
        
        System.out.println("ARRAY MINMAX");
        
        minmax = "MAX";
        
        System.out.println("=" + minmax(intarray, minmax));
        
        System.out.println("LIST MINMAX");
        List<Integer> list = new ArrayList<Integer>();
        list.add(5);
        list.add(1);
        list.add(2);
        list.add(6);
        list.add(4);
        list.add(3);
        list.add(7);
        
        minmax = "MIN";
        
        System.out.println("=" + minmax(list, minmax));
        
        System.out.println("MAP MINMAX");
        Map<Integer, Integer> map = new HashMap<Integer, Integer>();
	map.put(5, 3);
	map.put(1, 4);
	map.put(2, 6);
	map.put(6, 2);
	map.put(4, 1);
	map.put(3, 5);
        
        keyvalue = "VALUE";
        minmax = "MAX";
        
        System.out.println("=" + minmax(map, keyvalue, minmax));
    }
    
    public static Integer minmax(int[] intarray, String minmax) {
        List<Integer> list = new ArrayList<Integer>();
        
        for (int i: intarray) {
            list.add(i);
        }
        
        if (minmax.equals("MIN")) {
            return Collections.min(list);
        } else if (minmax.equals("MAX")) {
            return Collections.max(list);
        }
        
        return -1;
    }
    
    public static Integer minmax(List<Integer> list, String minmax) {
        if (minmax.equals("MIN")) {
            return Collections.min(list);
        } else if (minmax.equals("MAX")) {
            return Collections.max(list);
        }
        
        return -1;
    }
    
    public static Integer minmax(Map<Integer, Integer> map, String keyvalue, String minmax) {
        if (keyvalue.equals("KEY")) {
            if (minmax.equals("MIN")) {
                return Collections.min(map.keySet());
            } else if (minmax.equals("MAX")) {
                return Collections.max(map.keySet());
            }
        } else if (keyvalue.equals("VALUE")) {
            if (minmax.equals("MIN")) {
                return Collections.min(map.values());
            } else if (minmax.equals("MAX")) {
                return Collections.max(map.values());
            }
        }
        
        return -1;
    }
}
