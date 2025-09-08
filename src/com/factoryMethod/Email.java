package com.factoryMethod;

public class Email implements Notification{

	@Override
	public void send() {
		System.out.println("Sending msgs in Email..");
		
	}

}
