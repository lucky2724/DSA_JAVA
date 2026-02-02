package com.day08recursion;

public class RecursiomDemo {
	public static void a1() {
		a2();
		System.out.println("Called from main method -> a1");
	}

	public static void a2() {
		a3();
		System.out.println("Called from main method -> a2");
	}

	public static void a3() {
		a4();
		System.out.println("Called from main method -> a3");
	}

	public static void a4() {
		System.out.println("Called from main method -> a4");
	}

	public static void main(String[] args) {
		System.out.println("main method started...");
		a1();

	}
}
