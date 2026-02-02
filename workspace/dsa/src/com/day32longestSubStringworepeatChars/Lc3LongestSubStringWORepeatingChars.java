package com.day32longestSubStringworepeatChars;

import java.util.HashSet;
import java.util.Set;

public class Lc3LongestSubStringWORepeatingChars {
	public static void main(String[] args) {
		System.out.println("main method started");

		String s = "cadbzabcd";

		int l = 0;

		int ans = 0;

		Set<Character> hs = new HashSet<>();

		for (int i = 0; i < s.length(); i++) {
			char ch = s.charAt(i);
			if (!hs.contains(ch)) {
				hs.add(ch);
			} else {
				while (hs.contains(ch)) {
					hs.remove(s.charAt(l));
					l++;
				}
				hs.add(ch);
			}
			ans = Math.max(ans, i - l + 1);
		}

		System.out.println(ans);
	}
}
