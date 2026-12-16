package com.arrays;

public class MinMaxNumberDemo {

	public static void main(String[] args) {

		int[] numbers = { 55, 78, 20, 47, 1, 44 };
		
		int min=numbers[0];
		int max=numbers[0];
		
		for(int i=0;i<numbers.length;i++) {
			if(numbers[i]<min) {
				min=numbers[i];
			}
			if(numbers[i]>max) {
				max=numbers[i];
			}
		}
		System.out.println("MINNUMBER:"+min);
		System.out.println(("MAXNUBER:"+max));

	}

}
