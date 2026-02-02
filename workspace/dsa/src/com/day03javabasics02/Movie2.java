package com.day03javabasics02;

import java.util.Scanner;

public class Movie2 {
	int rating;
	String title;

	public static void main(String[] args) {
		System.out.println("main method started ...");
		Scanner sc = new Scanner(System.in);

		Movie2 m1 = new Movie2();
		m1.rating = sc.nextInt();
		m1.title = sc.next();

		System.out.println(m1.rating + " " + m1.title);

		Movie2 m2 = new Movie2();
		m2.rating = sc.nextInt();
		m2.title = sc.next();

		System.out.println(m2.rating + " " + m2.title);

		sc.close();
	}
}
