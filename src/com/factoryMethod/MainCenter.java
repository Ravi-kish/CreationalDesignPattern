package com.factoryMethod;

public class MainCenter {
 public void send(String mode) {
	 Notification notification = NotificationCenter.sendNotification(mode);
	 notification.send();
 }
	
}

