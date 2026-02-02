package com.day25TwopointersProblems;

public class PalindromeString {
	static boolean isPalindrome(String s) {
		int l = 0;
		int r = s.length() - 1;

		while (l < r) {
			if (s.charAt(l) != s.charAt(r)) {
				return false;
			}

			l++;
			r--;
		}

		return true;
	}

	public static void main(String[] args) {
		String s = "racecar";

		System.out.println(isPalindrome(s));
	}
}
