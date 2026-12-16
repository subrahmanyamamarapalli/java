package com.Collections;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

public class CollectionDemo8 {

	public static void main(String[] args) {
		System.out.println("Main method started");

		Collection<String> names = new ArrayList<>();

		names.add("Subbu");
		names.add("Virat");
		names.add("Rohit");
		names.add("Dhoni");
		names.add("Pandiya");

		// System.out.println(names);

//	      for(String name:names) {
//	    	  System.out.println(name);
//	      }

		Iterator<String> itr = names.iterator();

		while (itr.hasNext()) {
			// System.out.println(itr.next());
			String nm = itr.next();

			if (nm.equals("Dhoni")) {
				itr.remove();
			}
		}
		System.out.println(names);

	}

}
