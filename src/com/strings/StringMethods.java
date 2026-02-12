package com.strings;

import java.util.Arrays;

public class StringMethods {

	public static void main(String[] args) {
		String sub = "vasanth";
		String hey = "hello world";
		// methods
		System.out.println(sub.length());
		char c = hey.charAt(3);
		String substring = hey.substring(2, 8);
		System.out.println(substring);
		System.out.println(sub.equalsIgnoreCase(substring));
		System.out.println(sub.contains("anth"));
		// for split we will get array as output, so always use arrays.tostring if we
		// need to print putput
		String[] arr = hey.split("\\s+");
		System.out.println(Arrays.toString(arr));
	}

}
