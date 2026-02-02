package com.day34fruitIntoBaskets;

import java.util.HashSet;
import java.util.Set;

public class Lc904FruitIntoBaskets {
	public static void main(String[] args) {
		System.out.println("main method started");

		int[] arr = { 3, 3, 3, 1, 2, 1, 1, 2, 3, 3, 4 };

		int maxLength = 0;

		for (int i = 0; i < arr.length; i++) {
			Set<Integer> hs = new HashSet<>();
			for (int j = i; j < arr.length; j++) {
				hs.add(arr[j]);
				if (hs.size() > 2) {
					break;
				}
				maxLength = Math.max(maxLength, j - i + 1);
			}
		}
		System.out.println(maxLength);
	}
}
