package org.egworx.core_springboot.core.threads;

public class Ex1SyncThread extends Thread {
	private Ex1Counter counter;

    public Ex1SyncThread(Ex1Counter counter) {
        this.counter = counter;
    }

    public void run() {
        for (int i = 0; i < 1000; i++) {
            counter.increment();
        }
    }
}
