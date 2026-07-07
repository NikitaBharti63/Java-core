package com.exp.Array;

import java.util.Scanner;

public class swapNumbers {
	 public static void swapIndexes(int[] arr, int idx1, int idx2) {
         int temp = arr[idx1];
         arr[idx1] = arr[idx2];
         arr[idx2] = temp;
     }

	public static void main(String[] args) {
//			Scanner sc = new Scanner(System.in);
//			
//			System.out.println("Enter a : ");
//		    int a = sc.nextInt();
//		    
//		    System.out.println("Enter b : ");
//		    int b = sc.nextInt();
//		    
//		    int temp =a;
//	            a=b;
//	            b=temp;
		 int[] arr = {10, 20, 30, 40, 50};

         int idx1 = 1;
         int idx2 = 3;

         System.out.println("Before swapping:");
         for (int num : arr) {
             System.out.print(num + " ");
         }

         swapIndexes(arr, idx1, idx2);

         System.out.println("\nAfter swapping:");
         for (int num : arr) {
             System.out.print(num + " ");
            
     }
	}
}
