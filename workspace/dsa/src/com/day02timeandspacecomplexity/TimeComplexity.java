package com.day02timeandspacecomplexity;

public class TimeComplexity {
	public static void main(String[] args) {
		System.out.println("main method started !!");

		long start = System.nanoTime();

		for (int i = 1; i <= 5; i++) {
			
		}

		long end = System.nanoTime();

		long timeTaken = end - start;

		System.out.println("time Taken : " + timeTaken+" nano seconds");
	}
}
