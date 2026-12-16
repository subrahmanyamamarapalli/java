package com.Collections;

import java.util.ArrayList;
import java.util.Collection;

public class ColllectionDemo9 {

	public static void main(String[] args) {

		Collection<String> names = new ArrayList<>();

		names.add("Virat");
		names.add("Rohit");
		names.add("Rahul");
		names.add("Sachin");
		names.add("Dhoni");

		Collection<String> names1 = new ArrayList<>();

		names1.add("Virat Kohli");
		names1.add("Rohit sharma");
		names1.add("K L Rahul");
		names1.add("Sachin tendul");
		names1.add("Ms Dhoni");

		Collection<String> allNames = new ArrayList<>();

		allNames.addAll(names);
		allNames.addAll(names1);

		names.remove("Sachin");
		// System.out.println(names);
		names.removeAll(names);
		// System.out.println(allNames);
		// allNames.clear();
		allNames.removeAll(names);
		System.out.println(allNames);

	}

}
