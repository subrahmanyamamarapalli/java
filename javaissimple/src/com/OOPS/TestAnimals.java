package com.OOPS;

public class TestAnimals {

	public static void main(String[] args) {
		System.out.println("Welcome to animal park");

		System.out.println("***********************");
		Animals l = new Lion();

		l.sleep();
		l.eat();
		l.walk();
		l.sound();

		System.out.println("***********************");
		Animals c = new Cheetah();
		c.sleep();
		c.eat();
		c.walk();
		c.sound();

		Animals.breath();

		System.out.println("***********************");
		Animals m = new Monkey();
		m.sleep();
		m.eat();
		m.walk();
		m.sound();


	}

}
