package com.Collections;

import java.util.Stack;

public class TestStackDemo1 {

	public static void main(String[] args) {

		Stack<String> s = new Stack<>();

		s.push("Java");
		s.push("Spring");
		s.push("Spring Boot");
		s.push("React");
		s.push("Spring AI");
		s.push("Microservices");

		System.out.println(s.empty());
		System.out.println(s.peek());
		System.out.println(s.pop());
		System.out.println(s.search("Java"));
		System.out.println(s);

	}

}
