package org.egworx.core_springboot.core.threads;

public class Ex1SyncMain {
	public static void main(String[] args) {
		Ex1Counter counter = new Ex1Counter();
        Ex1SyncThread t1 = new Ex1SyncThread(counter);
        Ex1SyncThread t2 = new Ex1SyncThread(counter);

        t1.start();
        t2.start();

        try {
            t1.join();
            t2.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        System.out.println("Final count: " + counter.getCount());
	}

}
