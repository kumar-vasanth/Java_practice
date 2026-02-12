package com.arrays;

public class Two2DArray {

	public static void main(String[] args) {
		int arr[][] = new int[6][6];
		for (int rowindex = 0; rowindex < arr.length; rowindex++) {
			for (int colindex = 0; colindex < arr[rowindex].length; colindex++) {
				System.out.println(rowindex + " " + colindex);
			}
		}

		System.out.println(" ");
		int d[][] = new int[5][9];
	
		System.out.println(d.length);
		System.out.println(d[4].length);
	}

}
