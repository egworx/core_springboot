package org.egworx.core_springboot.core.threads;

public class Ex1Counter {
	private int count = 0;

    public synchronized void increment() {
        count++;
    }

    public int getCount() {
        return count;
    }
}
