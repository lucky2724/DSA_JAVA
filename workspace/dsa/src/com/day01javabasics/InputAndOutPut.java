package com.day01javabasics;

import java.util.Scanner;

public class InputAndOutPut {
	public static void main(String[] args) {
		System.out.println("main method started..");
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter a Integer value : ");
		int n = sc.nextInt();

		System.out.println("Enter a Byte value : ");
		byte b = sc.nextByte();

		System.out.println("Enter a short value : ");
		short s = sc.nextShort();

		System.out.println("Enter a long value :  ");
		long l = sc.nextLong();

		System.out.println("Enter a Float value : ");
		float f = sc.nextFloat();

		System.out.println("Enter a double value : ");
		double d = sc.nextDouble();

		System.out.println("Enter a Boolean value : ");
		boolean boo = sc.nextBoolean();

		System.out.println("Enter  a char value : ");
		char ch = sc.next().charAt(0);
		sc.nextLine();

		System.out.println("Enter a String Value : ");
		String str = sc.nextLine();

		System.out.println("Integer Value : " + n);
		System.out.println("Byte Valuev   : " + b);
		System.out.println("Short   Value : " + s);
		System.out.println("Long    Value : " + l);
		System.out.println("Float   Value : " + f);
		System.out.println("Double  Value : " + d);
		System.out.println("Boolean Value : " + boo);
		System.out.println("Char    Value : " + ch);
		System.out.println("String  Value : " + str);

		sc.close();

	}
}
