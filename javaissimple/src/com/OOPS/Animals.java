package com.OOPS;

public interface Animals {

	public static final String ORG_NAME="VCUBE";
	
	public abstract void sound();
	
	public abstract void eat();
	
	public abstract void walk();
	
	default void sleep() {
		System.out.println("Most of the animals sleep time is night");
	}
	 
	static void breath() {
		System.out.println("Every animal must breath to survival");
	}
}
