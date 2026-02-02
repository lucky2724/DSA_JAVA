package com.day09recursion02;

public class ReverseAString {
	static void reverseAString(char[] ch, int i, int j) {
		if (i >= j) {
			return;
		}

		char temp = ch[i];
		ch[i] = ch[j];
		ch[j] = temp;

		reverseAString(ch, i + 1, j - 1);

	}

	public static void main(String[] args) {
		System.out.println("main method started..");

		String s = "Lucky";

		char[] ch = s.toCharArray();

		reverseAString(ch, 0, ch.length - 1);

		String ans = new String(ch);
		
		System.out.println("Original String : " + s);

		System.out.println("Reversed String : " + ans);

	}
}
