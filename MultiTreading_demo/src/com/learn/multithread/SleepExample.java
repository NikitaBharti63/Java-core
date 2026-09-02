package com.learn.multithread;

public class SleepExample {

	public static void main(String[] args) {
		System.out.println("Started : ");
		
		for(int i =0; i<5; i++) {
			try {
				Thread.sleep(1000);
			}catch(InterruptedException e) {
				e.printStackTrace();	
			}
			System.out.println("Message : "+i);
			
		}
		System.out.println("ended : ");
	}

}
