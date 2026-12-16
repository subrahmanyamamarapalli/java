package com.Collections;

import java.util.ArrayList;
import java.util.Collection;
import java.util.jar.Attributes.Name;

public class CollectionDemo7 {

	public static void main(String[] args) {

		Collection<String> names = new ArrayList<>();
		names.add("Suubu");

		if (names.isEmpty()) {
			names.add("Balu");
			names.add("Rakesh");
			names.add("Vamsi");
			names.add("Balu");
		}
		System.out.println(names);

		Collection<String> c1 = new ArrayList<>();

		c1.add("A");
		c1.add("B");

		System.out.println(c1.hashCode());

		Collection<String> c2 = new ArrayList<>();

		c2.add("AB");

		System.out.println(c2.hashCode());
		System.out.println("AB".hashCode());

	}

}
