package org.egworx.core_springboot.core.object.comparator;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Ex1Main {
    public static void main(String[] args) {
        List<Ex1Aircraft> list = new ArrayList<Ex1Aircraft>();
        
        list.add(new Ex1Aircraft(3, "Lockheed", "F-35", 1, "RR", 2));
        list.add(new Ex1Aircraft(2, "McDonnell Douglas", "F-15", 2, "PP", 2));
        list.add(new Ex1Aircraft(5, "Boeing", "B-52", 8, "AA", 15));
        list.add(new Ex1Aircraft(1, "Vought", "A-7", 1, "FF", 2));
        list.add(new Ex1Aircraft(4, "General Dynamics", "F-16", 1, "BB", 1));
        
        for (Ex1Aircraft a: list) {
            System.out.print("====" + a.getSerial() + "=" + a.getMaker() + "=" + a.getModel());
        }
        
        Collections.sort(list, new Ex1AircraftComparator("MAKER"));
        System.out.println();
        
        for (Ex1Aircraft a: list) {
            System.out.print("====" + a.getSerial() + "=" + a.getMaker() + "=" + a.getModel());
        }
    }
}
