package org.egworx.core_springboot.core.algorithms;

import java.io.File;
import java.util.Arrays;

public class FileSystem {

	public static void main(String[] args) {
		traverse();

	}
	
	public static void traverse() {
		File[] files = new File("/Volumes/XHD4TB/MOVIES").listFiles();
		Arrays.sort(files);
		
		for (File file : files) {
			if (file.isDirectory()) {
				System.out.println("" + file.getName());
				
				File[] files2 = file.listFiles();
				Arrays.sort(files2);
				
				for (File file2 : files2) {
					if (file2.isDirectory()) {
						System.out.println("    --> " + file2.getName());
					} else {
						
					}
				}
			} else {
				
			}
		}
	}
}