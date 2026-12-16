package com.arrays;

import java.util.Arrays;

public class Incertionsorting {
	
	public static void main(String[]args) {
		
		int[]arr= {9,7,5,8,4,1,3,2,6};
		
		int temp;
		
		for(int i=1;i<arr.length;i++) {
			temp=arr[i];
			int j=i;
			
			while(j>0 && arr[j-1]>temp) {
				arr[j]=arr[j-1];
				j=j-1;
			}
			arr[j]=temp;	
		}
		System.out.println(Arrays.toString(arr));
}
}
