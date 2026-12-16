package com.Collections;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

public class TestListDemo2 {

	public static void main(String[] args) {

		List<Integer> numbers = new ArrayList<>();

		numbers.add(10);
		numbers.add(20);
		numbers.add(30);
		numbers.add(40);
		numbers.add(50);
		numbers.add(60);
		numbers.add(70);

		Iterator<Integer> itr = numbers.iterator();

		while (itr.hasNext()) {
			System.out.println(itr.next());
		}
		System.out.println("****************************");

		ListIterator<Integer> litr = numbers.listIterator();

		while (litr.hasNext()) {
			System.out.println(litr.next());
		}
		System.out.println("****************************");

		while (litr.hasPrevious()) {
			System.out.println(litr.previous());
		}

//			numbers.sort(Comparator.naturalOrder());
//			System.out.println(numbers);
//
//			numbers.sort(Comparator.reverseOrder());
//			System.out.println(numbers);
		}
	}


