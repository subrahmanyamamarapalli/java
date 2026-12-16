package com.arrays.Twopointers;

import java.util.Scanner;

public class Windowsum1 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int[] users = { 10, 20, 30, 40, 50, 60, 70, 80, 90 };
		System.out.println("Enetr window size");
		int days = sc.nextInt();
		int windowsum = 0;
		int avg = 0;

		for (int i = 0; i < days; i++) {
			windowsum = windowsum + users[i];
			avg = windowsum / days;
		}
		System.out.println("The first windowsum is:" + windowsum);
		System.out.println("Avg is:" + avg);

		for (int i = 1; i <= users.length - days; i++) {
			windowsum = windowsum - users[i - 1];
			windowsum = windowsum + users[i + days - 1];
			avg = windowsum / avg;

			System.out.println("Toatal users visited:" + windowsum);
			System.out.println("Avg is:" + avg);
		}

	}

}
