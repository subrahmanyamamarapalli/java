package com.Collections;

import java.util.ArrayList;
import java.util.Collection;

public class CollectionDemo2 {

	public static void main(String[] args) {

		Collection<Integer> c2 = new ArrayList<>();

		c2.add(10);
		c2.add(20);
		c2.add(30);
		c2.add(40);
		c2.add(50);
		c2.add(null);
		System.out.println(c2);
	}

}
