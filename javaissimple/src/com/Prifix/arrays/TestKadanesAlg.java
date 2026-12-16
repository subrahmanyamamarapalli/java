package com.Prifix.arrays;

public class TestKadanesAlg {

	public static void main(String[] args) {

		int[] nums = { 1, 2, 3, -4, -2 };

		System.out.println(maxsubArray(nums));

	}

	private static int maxsubArray(int[] nums) {

		int maxsum = nums[0];
		int currentsum = nums[0];

		for (int i = 1; i < nums.length; i++) {
			currentsum = Math.max(nums[i], currentsum + nums[i]);
			maxsum = Math.max(maxsum, currentsum);
		}
		return maxsum;
	}

}
