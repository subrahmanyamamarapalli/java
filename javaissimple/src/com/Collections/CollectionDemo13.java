package com.Collections;

import java.util.ArrayList;
import java.util.List;

public class CollectionDemo13 {

	public static void main(String[] args) {

		List<Integer> JersyNumber = new ArrayList<>();

		JersyNumber.add(18);
		JersyNumber.add(45);
		JersyNumber.add(1);
		JersyNumber.add(7);
		JersyNumber.add(99);
		JersyNumber.add(33);
		JersyNumber.add(3, 10);
		// JersyNumber.add(22,88); This is IndexOutofBoundsException

		System.out.println(JersyNumber);

	}

}
