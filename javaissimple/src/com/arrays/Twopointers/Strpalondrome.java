package com.arrays.Twopointers;

import java.util.Scanner;

public class Strpalondrome {
	static boolean ispalin(String str) {
		boolean status = true;

		int left = 0;
		int right = str.length() - 1;

		while (left < right) {
			if (str.charAt(left) != str.charAt(right)) {
				status = false;
				break;
			}
			left++;
			right--;
		}
		return status;
	}

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a string");
		String str = sc.next().toLowerCase();
		boolean status = ispalin(str);

		if (status) {
			System.out.println("The given string is palindrom");
		} else {
			System.out.println("The given string is not palindrom");
		}

	}

}
