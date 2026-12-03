package org.egworx.core_springboot.core.threads;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class Ex3SharedResource {
	private int counter = 0;
    private Lock lock = new ReentrantLock();

    public void increment() {
        lock.lock();
        
        try {
            counter++;
        } finally {
            lock.unlock();
        }
    }

    public int getCounter() {
        return counter;
    }
}