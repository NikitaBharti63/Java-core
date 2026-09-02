package com.learn.multithread;
/*
 Here main thread will wait to complete the thread object execution
*/
public class JoinExample {

	public static void main(String[] args) {
		System.out.println("Main method : ");

		Thread threadA = new Thread(() -> {
			;
			for (int i = 0; i <= 5; i++) {
				System.out.println(" Thread A : " + i);
				try {
					Thread.sleep(1000);
				} catch (InterruptedException e) {
					e.printStackTrace();
				}
			}

		});
		threadA.start();
		try {
			threadA.join();
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
		System.out.println("Main thread");
	}

}
