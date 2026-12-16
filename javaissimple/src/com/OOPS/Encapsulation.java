package com.OOPS;

class BankAccount{
	
	private double balance=1000000;
	
	public double getbalance() {
		return balance;
	}
	 
	public void withdraw(double ammount) {
		if(ammount<=balance) {
			balance= balance-ammount;
			System.out.println("Withdrawal Successful");
		}
		else {
			System.out.println("Infufficient Balnace");
		}
	}
}

public class Encapsulation {

	public static void main(String[] args) {
		
		BankAccount b =new BankAccount();
		
		b.withdraw(10000);
		
		System.out.println("Balance:"+b.getbalance());
	

	}

}
