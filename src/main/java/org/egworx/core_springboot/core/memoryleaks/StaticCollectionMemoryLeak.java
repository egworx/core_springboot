package org.egworx.core_springboot.core.memoryleaks;

import java.util.ArrayList;
import java.util.List;

public class StaticCollectionMemoryLeak {
	// The static collection acts as a GC Root and lives as long as the class is loaded.
	private static List<byte[]> list = new ArrayList<>();
	
	public static void main(String[] args) {
		// Run it with 
		staticListMemoryLeak();
	}
	
	public static void staticListMemoryLeak() {
		System.out.println("Starting list collection memory leak.");
		
		while (true) {
			// Allocate 1 MB chunks and store them in the static list.
			byte[] oneMegabyte = new byte[1024 * 1024];
			list.add(oneMegabyte);
			
			System.out.println("Allocated: " + list.size() + " MB");
		}
	}
}