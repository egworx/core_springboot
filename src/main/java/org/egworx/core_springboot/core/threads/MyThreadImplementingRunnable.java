package org.egworx.core_springboot.core.threads;

//Preferred way as it can extend a class and implement more interfaces
public class MyThreadImplementingRunnable implements Runnable {
	public static void main(String[] args) {
		Thread myThread1 = new Thread(new MyThreadImplementingRunnable());
		Thread myThread2 = new Thread(new MyThreadImplementingRunnable());
		
		myThread1.start();
		myThread2.start();
	}

	@Override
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