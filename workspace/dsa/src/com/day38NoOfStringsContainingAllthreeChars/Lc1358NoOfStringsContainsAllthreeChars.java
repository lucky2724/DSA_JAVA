package com.day38NoOfStringsContainingAllthreeChars;

public class Lc1358NoOfStringsContainsAllthreeChars {
	public static void main(String[] args) {
		System.out.println("main method started");

		String s = "abcabc";

		int[] arr = { -1, -1, -1, };
		int ans = 0;

		for (int i = 0; i < s.length(); i++) {
			char ch = s.charAt(i);

			arr[ch - 'a'] = i;

			int min = Math.min(arr[0], Math.min(arr[1], arr[2]));

			if (min >= 0) {
				ans += min + 1;
			}
		}

		System.out.println(ans);
	}
}
