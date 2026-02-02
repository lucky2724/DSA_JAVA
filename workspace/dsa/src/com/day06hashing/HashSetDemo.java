package com.day06hashing;

import java.util.HashSet;

public class HashSetDemo {
	public static void main(String[] args) {
		System.out.println("main method started..");

		HashSet<Integer> hs = new HashSet<>();

		hs.add(5);
		hs.add(3);
		hs.add(6);
		hs.add(5);
		hs.add(2);

		// add - O(1)
		System.out.println(hs);

		// check - O(1)
		System.out.println(hs.contains(5));
		System.out.println(hs.contains(19));

		// remove - O(1)
		System.out.println(hs.remove(2));
		System.out.println(hs);

		// size & empty - O(1)
		System.out.println(hs.size());
		System.out.println(hs.isEmpty());

		// clear - O(n)
		//hs.clear();

		// Iteration - O(1)
		for (int num : hs) {
			System.out.println(num);
		}
	}
}
