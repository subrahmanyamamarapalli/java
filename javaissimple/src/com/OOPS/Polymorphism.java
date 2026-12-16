package com.OOPS;

//Method overloading
class Payment {
	void pay(int amount) {
		System.out.println("Cash Payment:" + amount);
	}

	void pay(String upiId) {
		System.out.println("UPI Payment:" + upiId);
	}
}

public class Polymorphism {

	public static void main(String[] args) {
		Payment p = new Payment();

		p.pay(50);
		p.pay("subbu@upi");

	}

}
