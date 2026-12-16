package com.Collections;

import java.util.ArrayList;
import java.util.Collection;

public class CollectionDemo5 {

	public static void main(String[] args) {

		Collection<String> boys = new ArrayList<>();

		boys.add("Subbu");
		boys.add("Balu");
		boys.add("Msb");
		boys.add("Gani");
		boys.add("Bunny");
		boys.add("Karun");
		boys.add("Prasad");

		System.out.println(boys);

		Collection<String> girls = new ArrayList<>();

		girls.add("Shivani");
		girls.add("Divaya");
		girls.add("Sindhja");
		girls.add("Mavya");
		girls.add("Harika");

		System.out.println(girls);

		Collection<String> students = new ArrayList<>();

		students.addAll(boys);
		students.addAll(girls);

		boys.clear();
		System.out.println(boys);
		System.out.println(students);

		System.out.println(students.contains("balu"));
		System.out.println(students.contains("Balu"));

		Collection<String> kids = new ArrayList<>();

		kids.add("Ravi");

		System.out.println(students.containsAll(kids));
		System.out.println(students.containsAll(boys));
		System.out.println(students.containsAll(girls));

	}

}
