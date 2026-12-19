package com.Collections;

import java.util.SortedSet;
import java.util.TreeSet;

public class TestSortedSetDemo1 {

	public static void main(String[]args) {
		
		SortedSet<Integer> s = new TreeSet<>();
		
		s.add(45);
		s.add(18);
		s.add(1);
		s.add(7);
		s.add(10);
		s.add(33);
		s.add(77);
		
		
		System.out.println(s.first());//1,7,10,18,33,45,77
		System.out.println(s.last());
		System.out.println(s.headSet(18));
		System.out.println(s.tailSet(18));
		System.out.println(s.subSet(7,45));
		System.out.println(s);

	}

}
