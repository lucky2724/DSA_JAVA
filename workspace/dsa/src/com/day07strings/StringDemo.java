package com.day07strings;

public class StringDemo {
	public static void main(String[] args) {
		System.out.println("main method started..");

		String name = "Luckyy";

		System.out.println("Name : " + name);
		System.out.println("Address of name : " + System.identityHashCode(name));

		name += " Reddy";

		System.out.println("Name : " + name);
		System.out.println("New Address of name : " + System.identityHashCode(name));

		System.out.println(name.charAt(10));
		System.out.println(name.charAt(3));

		System.out.println(name.length());

		for (int i = 0; i < name.length(); i++) {
			System.out.print(name.charAt(i) + "  ");
		}

		System.out.println();

		for (int i = 0; i < name.length(); i++) {
			System.out.print(name.charAt(i) + " -> " + (int) name.charAt(i) + "  ");
		}

		System.out.println();
		System.out.println(name.charAt(2) + " -> " + ((int) name.charAt(2) - 'a' + 1) + "  ");

		System.out.println(name.substring(0, 5));

		System.out.println(name.substring(7));

		System.out.println(name.toUpperCase());

		System.out.println(name.toLowerCase());

		System.out.println(name.contains("Reddy"));

		System.out.println(name.startsWith("Luc"));
		
		System.out.println(name.endsWith("ddy"));
		
		System.out.println(name.indexOf('R'));
		
		System.out.println(name.lastIndexOf('d'));

	}
}
