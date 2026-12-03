package org.egworx.core_springboot.core.threads;

/*In this example, a periodic task is executed in a separate thread, simplifying the 
main program’s structure by offloading the task management to the thread.*/
public class Ex5PeriodicTask {
	public static void main(String[] args) {
		Runnable periodicTask = () -> {
            while (true) {
                try {
                    System.out.println("Periodic task execution");
                    Thread.sleep(2000); // Execute task every 2 seconds
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        };

        Thread taskThread = new Thread(periodicTask);
        taskThread.start();
	}
}