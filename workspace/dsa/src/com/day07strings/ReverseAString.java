package com.day07strings;

public class ReverseAString {
	public static void main(String[] args) {
		System.out.println("main method started..");

		String s1 = "Lucky";

		String rev = "";

		for (int i = s1.length()-1; i >= 0; i--) {
			rev += s1.charAt(i);
		}
		
		System.out.println("Reverse String : "+rev);
	}
}
