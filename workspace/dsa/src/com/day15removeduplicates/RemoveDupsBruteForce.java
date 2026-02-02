package com.day15removeduplicates;

import java.util.HashSet;

public class RemoveDupsBruteForce {
	static int removeDups(int arr[]) {
		HashSet<Integer> hs = new HashSet<>();

		for (int num : arr) {
			hs.add(num);
		}

		return hs.size();
	}

	public static void main(String[] args) {
		System.out.println("main method started");

		int arr[] = { 0, 0, 1, 1, 1, 2, 2, 3, 3, 4,5,5 };

		System.out.println(removeDups(arr));
	}
}
