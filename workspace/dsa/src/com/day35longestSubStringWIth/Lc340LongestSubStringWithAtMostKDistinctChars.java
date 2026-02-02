package com.day35longestSubStringWIth;

import java.util.HashMap;

public class Lc340LongestSubStringWithAtMostKDistinctChars {
	public static void main(String[] args) {
		System.out.println("main method started..");

		String s = "aababbcaacc";

		int l = 0;

		int ans = 0;

		HashMap<Character, Integer> hm = new HashMap<>();

		for (int i = 0; i < s.length(); i++) {
			char ch = s.charAt(i);
			hm.put(ch, hm.getOrDefault(ch, 0) + 1);

			while (hm.size() > 2) {
				char ch2 = s.charAt(l);
				hm.put(ch2, hm.get(ch2)-1);

				if (hm.get(ch2) == 0) {
					hm.remove(ch2);
				}
				l++;
			}

			ans = Math.max(ans, i - l + 1);

		}

		System.out.println(ans);

	}
}
