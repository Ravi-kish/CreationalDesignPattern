package com.creationalDesignPattern;


public class SingletonPattern {
	
	private SingletonPattern() {
		
	}
	public static class Holder{
		private static final SingletonPattern singleton = new SingletonPattern();
		
		public static SingletonPattern getInstace() {
			return Holder.singleton;
		}

		
	}
	

	public static void main(String[] args) {
		SingletonPattern singleton = Holder.getInstace();
		System.out.println(singleton);
		SingletonPattern singleton1 = Holder.getInstace();
		System.out.println(singleton1);
	}

}
