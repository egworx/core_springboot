package org.egworx.core_springboot.core.algorithms;

public class StaticBlock {
    static int i = 17;
    static int j = 33;
    
    static {
        System.out.println("The values are: " + i + " = " + j);
    }
    
    public static void main(String[] args) {
        System.out.println("Testing the static block");
    }
}