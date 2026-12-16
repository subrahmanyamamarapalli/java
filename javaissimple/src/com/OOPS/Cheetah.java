package com.OOPS;

public class Cheetah implements Animals {

	@Override
	public void sound() {
		System.out.println("Cheetah sound like ");
	}

	@Override
	public void eat() {
		System.out.println("Cheetah eats fresh meet");

	}

	@Override
	public void walk() {
		System.out.println("Cheetah walk and also run");

	}

	@Override
	public void sleep() {
		System.out.println("Cheetah dont sleep at night");

	}

}
