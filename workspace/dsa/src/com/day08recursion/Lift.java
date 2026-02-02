package com.day08recursion;

public class Lift {

	static void lift(int n) {
		if (n == 0) {
			return;
		}

		System.out.println("Lift down to : " + n);

		n--;

		lift(n);

		System.out.println("lift Returned from : " + n);
	}

	public static void main(String[] args) {
		System.out.println("main method started...");

		int n = 5;
		
		lift(n);

	}
}
