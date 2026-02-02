package com.day34fruitIntoBaskets;

import java.util.HashMap;

public class BetterApproch {
	public static void main(String[] args) {
		int[] arr = { 3, 3, 3, 1, 2, 1, 1, 2, 3, 3, 4 };

		int ans = 0;

		int l = 0;

		HashMap<Integer, Integer> hm = new HashMap<>();

		for (int i = 0; i < arr.length; i++) {
			hm.put(arr[i], hm.getOrDefault(arr[i], 0) + 1);

			while (hm.size() > 2) {
				int val = arr[l];
				hm.put(val, hm.get(val) - 1);
				if (hm.get(val) == 0) {
					hm.remove(val);
				}
				l++;
			}
			ans = Math.max(ans, i - l + 1);
		}
		System.out.println(ans);
	}
}
