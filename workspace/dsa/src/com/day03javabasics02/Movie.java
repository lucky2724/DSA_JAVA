package com.day03javabasics02;

import java.util.Scanner;

public class Movie {
	public static void main(String[] args) {
		System.out.println("main method started !!");
		int rating;
		String title;

		Scanner sc = new Scanner(System.in);
		rating = sc.nextInt();
		title = sc.next();

		System.out.println(rating + "  " + title);

		sc.close();
	}
}
