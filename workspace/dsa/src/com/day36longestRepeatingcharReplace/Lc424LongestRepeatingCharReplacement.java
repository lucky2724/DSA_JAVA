package com.day36longestRepeatingcharReplace;

public class Lc424LongestRepeatingCharReplacement {
	public static void main(String[] args) {
		String s = "AABCCDABBB";
		int k = 2;

		int[] freq = new int[26];

		int l = 0;
		int maxFreq = 0;
		int ans = 0;

		for (int r = 0; r < s.length(); r++) {
			int idx = s.charAt(r) - 'A';
			freq[idx]++;

			maxFreq = Math.max(maxFreq, freq[idx]);

			while ((r - l + 1) - maxFreq > k) {
				freq[s.charAt(l) - 'A']--;
				l++;
			}

			ans = Math.max(ans, r - l + 1);
		}

		System.out.println(ans);
	}
}
