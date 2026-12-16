package com.arrays.Twopointers;

import java.util.Arrays;

public class TestDemo1 {
	static void reverseArray(int[] arr) {
		int left = 0;
		int right = arr.length - 1;

		while (left < right) {
			int temp = arr[left];
			arr[left] = arr[right];
			arr[right] = temp;
			left++;
			right--;
		}
	}

	public static void main(String[] args) {
		System.out.println("Main method started");
		int[] arr = { 1, 2, 3, 4, 5, 6, 7, 8, 9 };
		reverseArray(arr);
		System.out.println("After sorting");
		System.out.println(Arrays.toString(arr));

	}
}
