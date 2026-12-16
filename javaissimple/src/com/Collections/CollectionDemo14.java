package com.Collections;

import java.util.ArrayList;
import java.util.Collection;

public class CollectionDemo14 {

	public static void main(String[] args) {

		Collection<String> fruits = new ArrayList<>();

		fruits.add("mango");
		fruits.add("banana");
		fruits.add("orabge");
		fruits.add("pineapple");
		fruits.add("apple");

		System.out.println(fruits);

		Collection<String> vegetables = new ArrayList<>();

		vegetables.add("tomato");
		vegetables.add("potato");
		vegetables.add("brinjal");
		vegetables.add("banana");
		vegetables.add("tomato");

		System.out.println(vegetables);

		fruits.retainAll(vegetables);
		System.out.println(fruits);

	}

}
