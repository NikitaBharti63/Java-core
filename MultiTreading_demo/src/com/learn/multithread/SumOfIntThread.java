package com.learn.multithread;

public class SumOfIntThread {

	public static void main(String[] args) throws InterruptedException {
		//to calculate the time
		long startTime = System.currentTimeMillis();
		long result =0;
		 
		SumThread thread1 = new SumThread(0, Integer.MAX_VALUE/2);
		SumThread thread2 = new SumThread((Integer.MAX_VALUE/2)+1, Integer.MAX_VALUE);
		
		thread1.start();
		thread2.start();
		/*this method, let the main() Thread to wait for the 
		thread object result to complete business logic 
		
		need to throws the InterruptedException
		*/
		thread1.join();
		thread2.join();
		result = thread1.getResult() +thread2.getResult();
		System.out.println(result);
		
		long endTime = System.currentTimeMillis();
		System.out.println("total time taken : " +(endTime-startTime));
	
	}

}
