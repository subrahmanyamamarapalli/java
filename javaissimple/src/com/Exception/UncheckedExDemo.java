package com.Exception;

public class UncheckedExDemo {
	public static void main(String[] rgs) {
		System.out.println("Mainmethod started!!");
		try {
			int a = 100;
			int b = 0;
			int c = a / b;

			String str = "Java is simple";
			System.out.println(str.charAt(c));
		} catch (ArithmeticException e) {
			System.out.println(e.getMessage());
		}
		System.out.println("Mainmethod started!!");
	}

}
