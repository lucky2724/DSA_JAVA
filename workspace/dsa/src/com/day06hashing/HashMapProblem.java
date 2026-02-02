package com.day06hashing;

import java.util.HashMap;

public class HashMapProblem {
	public static void main(String[] args) {
		System.out.println("main method started..");

		int arr[] = { 1, 2, 3, 1, 2, 32, 4, 5, 3, 4 };

		HashMap<Integer, Integer> hm = new HashMap<>();

		for (int num : arr) {
			hm.put(num, hm.getOrDefault(num, 0) + 1);
		}

		System.out.println(hm);

		for (int num : hm.keySet()) {
			if (hm.get(num) == 2) {
				System.out.println(num + " -> " + hm.get(num));
			}
		}
	}
}
