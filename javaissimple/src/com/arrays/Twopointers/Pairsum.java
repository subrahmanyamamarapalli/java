package com.arrays.Twopointers;

import java.util.Scanner;

public class Pairsum {
	static void targetsum(int[] arr, int target) {
		int left = 0;
		int right = arr.length - 1;  

		while (left < right) {
			int sum = arr[left] + arr[right];

			if (sum == target) {
				System.out.println(arr[left] + "---->" + arr[right] + " at index of " + left + " at index of " + right);
				return;
			} else if (sum < target) {
				left++;
			} else {
				right--;
			}
		}
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enetr the targetsum");
		int[] arr = { 2, 4, 5, 6, 7, 9 };
		int target = sc.nextInt();
		targetsum(arr, target);

	}

}
