package com.day09recursion02;

public class CheckPrimeOrNot {
	static boolean isPrime(int i, int n) {

		if (n <= 1) {
			return false;

		}
		if (i * i > n) {
			return true;
		}

		if (n % i == 0) {
			return false;
		}

		return isPrime(i + 1, n);
	}

	public static void main(String[] args) {
		System.out.println("main method started..");

		int n = 5;

		System.out.println(isPrime(2, n));
	}
}
