package com.exp.Array2D;

public class rowToColoumn {

	public static void main(String[] args) {
		int[][] arr = {{5, 6, 7},
		               {12, 13, 14},
		               {9, 12, 15}};
		
		int n = arr.length;
		int m = arr.length;
		
		System.out.println("Rows changed to Columns:");
		for (int j = 0; j < m; j++) {
			for (int i = 0; i < n; i++) {
				System.out.print(arr[i][j] + " ");
				}
			System.out.println(); }
			}
}

