package com.day09recursion02;

public class DigitalRoot {
	static int digitSum(int n) {
		if (n == 0) {
			return 0;
		}

		return n % 10 + digitSum(n/10);

	}

	static int singleDigit(int n) {
		if (n <= 9) {
			return n;
		}

		n = digitSum(n);

		return singleDigit(n);
	}

	public static void main(String[] args) {
		System.out.println("main method started..");

		int n = 12345;

		System.out.println(digitSum(n));

		System.out.println(singleDigit(digitSum(n)));
	}
}
