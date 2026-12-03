package org.egworx.core_springboot.core.threads;

/*In this example, a Lock is used to synchronize access to a shared resource, 
ensuring that the counter is incremented safely by multiple threads.*/
public class Ex3SynchronizedMain {
	public static void main(String[] args) {
		Ex3SharedResource resource = new Ex3SharedResource();

        Runnable task = () -> {
            for (int i = 0; i < 1000; i++) {
                resource.increment();
            }
        };

        Thread t1 = new Thread(task);
        Thread t2 = new Thread(task);

        t1.start();
        t2.start();

        try {
            t1.join();
            t2.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        System.out.println("Final counter value: " + resource.getCounter());
	}
}