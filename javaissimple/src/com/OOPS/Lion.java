package com.OOPS;

public class Lion implements Animals {

	@Override
	public void sound() {
		System.out.println("Sound like a hunt");
	}

	@Override
	public void eat() {
		System.out.println("Lion eats fresh flesh ");
	}

	@Override
	public void walk() {
		System.out.println("Walk with full confidence ");
	}
}
