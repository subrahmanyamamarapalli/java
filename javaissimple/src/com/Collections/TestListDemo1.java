package com.Collections;

import java.util.ArrayList;
import java.util.List;

public class TestListDemo1 {

	public static void main(String[] args) {

		List<Integer> numbers = new ArrayList<>();

		numbers.add(10);
		numbers.add(20);
		numbers.add(1, 30);
		numbers.add(50);
		numbers.add(0, 40);
		numbers.add(60);
		numbers.add(3, 70);
		numbers.add(50);
		numbers.add(4, 80);
		numbers.add(90);

		numbers.set(7, 100);
		//numbers.remove(20); //CE

		for (int i = 0; i < numbers.size(); i++) {
			System.out.println(numbers.get(i));
		}
		
		//numbers.remove(numbers.indexOf(20));

		System.out.println(numbers);
	}

}
