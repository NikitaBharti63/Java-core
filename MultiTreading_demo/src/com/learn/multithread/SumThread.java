package com.learn.multithread;

public class SumThread extends Thread {

	// instance variable
	private int startIndex;
	private int endIndex;
	private long result;
	
	//constructor
	public  SumThread(int startIndex, int endIndex) {
		this.startIndex = startIndex;
		this.endIndex = endIndex;
	}
	@Override
	public void run() {
		for(int i = startIndex; i<endIndex; i++) {
			result = result+i;
		}
	}
	
	public long getResult() {
		return result;
	}

}
