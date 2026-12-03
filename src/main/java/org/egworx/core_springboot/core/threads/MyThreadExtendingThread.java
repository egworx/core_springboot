package org.egworx.core_springboot.core.threads;

//Not preferred as it cannot extend any other class
public class MyThreadExtendingThread extends Thread {
	public static void main(String[] args) {
		MyThreadExtendingThread myThread1 = new MyThreadExtendingThread();
		MyThreadExtendingThread myThread2 = new MyThreadExtendingThread();
		
		myThread1.start();
		myThread2.start();
	}
	
	public void run() {
        for (int i = 0; i < 5; i++) {
            System.out.println(Thread.currentThread().getName() + " - " + i);
            
            try {
                Thread.sleep(1000); // Sleep for 1 second
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}