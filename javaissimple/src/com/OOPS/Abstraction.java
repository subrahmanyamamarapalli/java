package com.OOPS;

abstract class ATM {

	abstract void withdraw();

	void checkBalance() {
		System.out.println("Checking Balance");
	}
}

class SBI extends ATM {
	
	void withdraw() {
		System.out.println("SBI Withdrawal successful");
	}
}

public class Abstraction {
	
	public static void main(String[] args) {
		
		SBI s =new SBI();
		s.withdraw();
		s.checkBalance();

	}

}
