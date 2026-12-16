package com.Collections;

import java.util.ArrayList;
import java.util.List;

public class CollectionDemo12 {

	public static void main(String[] args) {

		List<String> names = new ArrayList<>();

		names.add("Abhisheik Sharma");
		names.add("Vaibhav Sooryavansi");
		names.add("Shubman Gill");
		names.add("Surya Kumar Yadhav");
		names.add("Tilak Varma");
		names.add("Ahreyash Iyer");
		names.add(2, "AxerPatel");
		names.add(3, "Harshdeep");

		System.out.println(names);

	}

}
