package org.egworx.core_springboot.component;

import org.springframework.stereotype.Component;

@Component
public class NotificationManager {
	public void sendNotifications(String type) {
		try {
            Thread.sleep(8000); // Simulate sending notification delay
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
	}
}
