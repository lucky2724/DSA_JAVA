package com.day06hashing;

import java.util.HashSet;

public class HashSetProblem {
	public static void main(String[] args) {
		System.out.println("main method started..");

		HashSet<Integer> hs = new HashSet<>();

		int arr[] = { 2, 2, 3, 4, 5, 6, 5 };

		for (int i : arr) {
			hs.add(i);
		}

		System.out.println(hs);

		System.out.println("Array length : " + arr.length);
		System.out.println("HashSet length : " + hs.size());
	}
}
