package com.arrays;

import java.util.Scanner;

public class RevereseArray {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter array size");
		int n = sc.nextInt();

		int[] a = new int[n];

		System.out.println("enter array elements");
		for (int i = 0; i < n; i++) {
			a[i] = sc.nextInt();
		}

		System.out.println("reversed array");
		for (int i = n - 1; i >= 0; i--) {
			System.out.println(a[i] + " ");

		}
	}

}
