package com.day01javabasics;

public class TypeCasting {
	public static void main(String[] args) {
		System.out.println("main method started..");
		
		//Implicit Type Casting 
		
		byte a=10;
		int b=a;
		
		System.out.println(a);
		System.out.println(b);
		
		//explicit type casting
		double d=23.45;
		int s=(int)d; 
		
		System.out.println(d);
		System.out.println(s);
	}
}
