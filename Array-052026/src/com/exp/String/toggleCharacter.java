package com.exp.String;

//Given a char[] which contains only small and capital letter, toggle them.
public class toggleCharacter {

	public static void main(String[] args) {
		char[] ch = {'a','B','c','d','e'};
	
		for(int i =0; i<ch.length; i++) {
			if(ch[i]>=65 && ch[i]<=90) {
				ch[i] = (char) (ch[i]+32);
			} else {
				ch[i] = (char) (ch[i]-32);
			}
		}
		System.out.println(ch);
	}

}
