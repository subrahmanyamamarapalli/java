package com.constructor;
//Default Constructor
public class StudentDemo {
	static int Sid;
	static String Sname;
	
	public static void main(String[]args) {
		StudentDemo s1 = new StudentDemo();
		s1.Sid=18;
		s1.Sname="Subbu";
		s1.StudentInfo();
		System.out.println(s1.Sid);
		System.out.println(s1.Sname);
		System.out.println("*********************");
		StudentDemo s2 =new StudentDemo();
		s2.Sid=49;
		s2.Sname="Balu";
	    s2.StudentInfo();
		System.out.println(s2.Sid);
		System.out.println(s2.Sname);
		
	}
	static void StudentInfo() {
		System.out.println("Student ID:"+Sid);
		System.out.println("Student NAME:"+Sname);
	}

}
