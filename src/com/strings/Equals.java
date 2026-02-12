package com.strings;

public class Equals {

	public static void main(String[] args) {

		String s1 = "vasanth";
		String s2 = "vasanth";
		String s3 = "Vasanth";
		System.out.println(s1.hashCode());
		System.out.println(s3.hashCode());
		System.out.println(s1 == s3);
		System.out.println(s1 == s2);
		System.out.println(s1.equals(s3));
		System.out.println(s1.equalsIgnoreCase(s3));
	}

}
