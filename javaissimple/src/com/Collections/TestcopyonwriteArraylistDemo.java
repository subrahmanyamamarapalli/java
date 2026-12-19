package com.Collections;

import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class TestcopyonwriteArraylistDemo {

	public static void main(String[] args) {

		List<Integer> list = new CopyOnWriteArrayList<>();

		list.add(50);
		list.add(60);
		list.add(70);
		list.add(80);
		list.add(90);

		Iterator<Integer> it = list.iterator();

		while (it.hasNext()) {
			System.out.println(it.next());
			list.add(100);
		}

		System.out.println(list);

	}

}
