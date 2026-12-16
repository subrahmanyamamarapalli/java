package com.Collections;

class Student {

}

public class CollectionDemo11 {

	public static void main(String[] args) {
		Student s1 = new Student();
		Object[] objs = new Object[10];

		objs[0] = "Subbu";
		objs[1] = 100;
		objs[2] = 10.5;
		objs[3] = 276.7f;
		objs[4] = 8752764l;
		objs[5] = s1;

		for (Object o : objs) {
			System.out.println(o);
		}
	}

}
