package com.Collections;

import java.util.ArrayList;
import java.util.Collection;

//convert Collection in to Array
public class CollectionDemo10 {

	public static void main(String[] args) {

		Collection<String> names = new ArrayList<>();

		names.add("Subbu");
		names.add("Balu");
		names.add("Karthik");
		names.add("Siva");
		names.add("Kishor");

		Object[] obj = names.toArray();

		for (Object o : obj) {
			System.out.println(o);
		}
		System.out.println("*******************************");

		String[] strList = names.toArray(new String[names.size()]);

		for (String s : strList) {
			System.out.println(s);
		}

	}

}
