package com.OOPS;
//Method overriding

class Animal {
	void sound() {
		System.out.println("Animal make sound");
	}
}

class Dog extends Animal {
	void sound() {
		System.out.println("Dog Sounds like Boww");
	}
}

class Cat extends Animal {
	void sound() {
		System.out.println("Cat Sounds like Meows");
	}
}

public class PolTest {

	public static void main(String[] args) {

		Animal a = new Animal();
		a.sound();
		
		Animal b =new Dog();
		b.sound();
		
		Animal c = new Cat();
		c.sound();
		
		

	}

}
