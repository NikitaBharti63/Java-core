package com.exp.Array;

// Given N array element, check if there exists a pair(i,j) such that arr[i]+arr[j} == k and i!=j;
public class twoSum {
	public static boolean twoSumNumber(int arr[], int k) {
		int n = arr.length;
		for(int i =0; i<n-1; i++) {
			for(int j=i+1; j<n; j++) {
				if(arr[i] + arr[j] == k) {
					return true;
					}
				}
			}
		return false;
		}

	public static void main(String[] args) {
		int k = 12;
		int[] arr = {10, 20,67, 40, 50};
		boolean result = twoSumNumber(arr, k);
        System.out.println("Pair exists: " + result);
    }
}

