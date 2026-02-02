package com.day09recursion02;

public class SumOfDigits {
	static int sod(int n) {
		if (n == 0) {
			return 0;
		}

		return n % 10 + sod(n/10);
	}

	public static void main(String[] args) {
		System.out.println("main method started..");

		int n = 529;

		System.out.println(sod(n));
	}
}
