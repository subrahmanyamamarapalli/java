package com.OOPS;

class Vehicle {
	void start() {
		System.out.println("Vehicle is Starting");
	}

	void stop() {
		System.out.println("Vehicle is Stopping");
	}
}

class Car extends Vehicle {
	void music() {
		System.out.println("Car Music is Playing");
	}

	void indicaters() {
		System.out.println("Car Indicaters Are Blinking");
	}
}

public class Inheritance {

	public static void main(String[] args) {

		Car c = new Car();

		c.start();
		c.stop();
		c.music();
		c.indicaters();

	}

}
