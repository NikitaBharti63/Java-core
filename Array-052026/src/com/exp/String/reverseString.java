package com.exp.String;

public class reverseString {

	public static void main(String[] args) {
		String str = "Nikita";
		char[] ch = str.toCharArray();
		int start=0;
		int end =ch.length-1;
		
		while (start<end) {
			int temp = ch[start];
			ch[start] =ch[end];
			ch[end] = (char) temp;
			start ++;
			end--;
		}
//		str = new String(ch);
//		System.out.println(str);
		System.out.println(ch);
	}
	
	 

}
