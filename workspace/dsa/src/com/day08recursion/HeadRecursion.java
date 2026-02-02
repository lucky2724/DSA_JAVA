package com.day08recursion;

public class HeadRecursion {
	static void a(int n) {
		if (n == 5) {
			return;
		}

		n++;
		
		//System.out.println(n);

		a(n);

		System.out.println(n);
	}

	public static void main(String[] args) {
		System.out.println("main method started..");

		int n = 0;

		a(n);

	}
}
