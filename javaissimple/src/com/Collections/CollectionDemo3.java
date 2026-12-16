package com.Collections;

import java.util.ArrayList;
import java.util.Collection;

public class CollectionDemo3 {
	
	public static void main(String[]args) {
		
		Collection<Object> c3= new ArrayList<>();
		
		c3.add("Gani");
		c3.add(1.5f);
		c3.add(10.05);
		c3.add(737372372667l);
		c3.add("Karun");
		c3.add("Bunny");
		c3.add("A");
		c3.add(18);
		c3.add(null);
		
		System.out.println(c3);
	}

}
