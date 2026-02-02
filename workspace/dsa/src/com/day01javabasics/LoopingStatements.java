package com.day01javabasics;

public class LoopingStatements {
	public static void main(String[] args) {
		System.out.println("main method started");

		for (int i = 1; i <= 10; i++) {
			if (10 % i == 0) {
				System.out.println("factor : " + i);
			}
		}

		int i = 0;

		while (i <= 5) {
			System.out.println("Hllo -> " + i);
			i++;
		}
	}
}
