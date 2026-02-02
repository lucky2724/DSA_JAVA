package com.day14validpalindrome;

public class PalindromeBruteForce {
	static boolean isPalindrome(String s) {

		String rev = "";

		for (int i = s.length() - 1; i >= 0; i--) {
			rev += s.charAt(i);
		}

		return rev.equalsIgnoreCase(s);

	}

	public static void main(String[] args) {
		System.out.println("main method started..");

		String s = "abcba";

		// Tc - O(n) SC - O(n)

		System.out.println(isPalindrome(s));

		if (isPalindrome(s)) {
			System.out.println(s + " is Palindrome");
		} else {
			System.out.println(s + " is Not a  Palindrome");
		}
	}
}
