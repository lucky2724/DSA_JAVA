package com.day09recursion02;

public class PalindromeString {
	static boolean isPalindrome(String s, int l, int r) {
		if (s.charAt(l) != s.charAt(r)) {
			return false;
		}

		if (l >= r) {
			return true;
		}

		return isPalindrome(s, l+1, r-1);
	}

	public static void main(String[] args) {
		System.out.println("main method started..");

		String s = "racecar";

		int l = 0;

		int r = s.length() - 1;
		
		System.out.println(isPalindrome(s,l,r));

	}
}
