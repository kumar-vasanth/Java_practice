package com.arrays;

public class JaggedArrays {

	public static void main(String[] args) {
		int j[][] = new int[2][];
		System.out.println(j.length);
		j[0] = new int[] { 2, 3, 4 };
		j[1] = new int[] { 3, 5, 6, 7, 8, 9, 0 };
		System.out.println(j[1].length);
		// iterate and print array
		for (int rowindex = 0; rowindex < j.length; rowindex++) {
			for (int colindex = 0; colindex < j[rowindex].length; colindex++) {
				System.out.print(j[rowindex][colindex]+ " ");
			}
			System.out.println();
		}

	}

}
