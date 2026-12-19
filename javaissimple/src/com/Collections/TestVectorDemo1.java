package com.Collections;

import java.util.Enumeration;
import java.util.Vector;

public class TestVectorDemo1 {

	public static void main(String[] args) {

		Vector<Integer> v = new Vector<>();

		v.addElement(10);
		v.addElement(20);
		v.addElement(30);
		v.addElement(40);
		v.addElement(50);
		v.addElement(60);
		v.addElement(70);
		v.addElement(80);
		v.addElement(90);

		Enumeration<Integer> en = v.elements();
		while (en.hasMoreElements()) {
			System.out.println(en.nextElement());
		}

		System.out.println(v);
		System.out.println(v.size());

	}

}
