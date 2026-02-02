package com.day02timeandspacecomplexity;

public class TimeComplexity02 {
	public static void main(String[] args) {
		System.out.println("main method started..");
		for (int i = 1; i <= 5; i++) {
			System.out.println(i); // approximate 15 operations performed
									// so TC = O(15)
		}

		for (int i = 1; i <= 100; i++) {
			System.out.println(i);      //300+2
										//so TC = O(302)
		}
	}
}
