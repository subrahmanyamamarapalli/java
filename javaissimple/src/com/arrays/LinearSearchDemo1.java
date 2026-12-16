package com.arrays;

import java.util.Scanner;

public class LinearSearchDemo1 {

	public static void main(String[] args) {
		System.out.println("Main method started");
		int[] arr = { 49, 38, 75, 83, 99 };
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a element ot find");

		int value = sc.nextInt();
		boolean status = false;
		
		for (int i = 0; i < arr.length; i++) {
			if (arr[i] == value) {
				System.out.println("Element found at index:" + i);
				status = true;
				break;
			}
		}
		if (!status) {
			System.out.println("Element not found !!");
		}

	}

}
