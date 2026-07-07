package com.exp.Array;

import java.util.Arrays;

//Read an array of n length and print the sum of element.


public class sumOfArray {

	public static void main(String[] args) {
	    int[] arr = {9,5,6,7,4,6,7,0,12};
	    System.out.println(Arrays.toString(arr));
	    
	    int sum = 0;
	    int n= arr.length;
	    for(int i=0; i<n; i++) {
	      sum += arr[i];	
	    }
	    
	    System.out.println("Sum of elements: " + sum);
	}
}
