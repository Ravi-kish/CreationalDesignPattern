package com.factoryMethod;

public class NotificationCenter {
	
	public static Notification sendNotification(String mode) {
		if(mode.equalsIgnoreCase("Whatsapp")) {
			return new Whatsapp();
		} else if(mode.equalsIgnoreCase("Email")) {
			return new Email();
		}else if(mode.equalsIgnoreCase("Insta")) {
			return new Insta();
		}
		throw new IllegalArgumentException("Unknown logistics mode: " + mode);
			
	}
}
