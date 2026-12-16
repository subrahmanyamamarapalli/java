package com.Collections;

import java.util.ArrayList;
import java.util.Collection;

public class Collection1 {

	public static void main(String[] args) {

		Collection<String> c1 = new ArrayList<>();

		c1.add("Subbu");
		c1.add("JAVA");
		c1.add("Hello");
		c1.add("Balu");
		c1.add("Subbu");
		c1.add(null);
		System.out.println(c1);

	}

}
