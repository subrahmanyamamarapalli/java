package com.arrays;

import java.util.Scanner;

public class LinearSearchDemo {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int[] arr = { 3, 7, 9, 2, 1, 8, 5 };

		System.out.println("Enter a element to find");
		int key = sc.nextInt();
		boolean status = false;

		for (int i = 0; i < arr.length; i++) {
			if (arr[i] == key) {
				System.out.println("Elenent fuond at index:" + i);
				status = true;
				break;
			}
		}
		if (!status) {
			System.out.println("Element not found");
		}
	}

}