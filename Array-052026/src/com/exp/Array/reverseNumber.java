package com.exp.Array;

import java.lang.reflect.Array;

public class reverseNumber {
	public static void reverse(int arr[]) {
		int sp = 0;
		int ep = arr.length-1;
		
		while(sp<ep) {
			int temp= arr[sp];
			arr[sp] = arr[ep];
			arr[ep] = temp;
			sp++;
			ep--;		
		}
	}
		
	public static void main(String[] args) {
		int[] arr = {10, 20,67, 40, 50};
		reverse(arr);
		for(int num : arr) {
			System.out.print(num + " ");
	        }
		
	}
}
