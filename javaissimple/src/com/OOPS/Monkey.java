package com.OOPS;

public class Monkey implements Animals {

	@Override
	public void sound() {
		System.out.println("Monkey sounds like woop");

	}

	@Override
	public void eat() {
		System.out.println("MOnkey eat fruts");

	}

	@Override
	public void walk() {
		System.out.println("Monkey can walk and also jump");

	}

}
