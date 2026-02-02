package com.day14validpalindrome;

public class ReverseAString {
	static String reverse(String s) {
		char[] arr = s.toCharArray();

		int l = 0;
		int r = arr.length - 1;

		while (l < r) {
			char temp = arr[l];
			arr[l] = arr[r];
			arr[r] = temp;

			l++;
			r--;
		}
		String reverse = new String(arr);

		return reverse;
	}

	public static void main(String[] args) {
		System.out.println("main method started..");

		String s = "Lucky";

		System.out.println("Original String : " + s);
		System.out.println("Reverse String : " + reverse(s));
	}
}
