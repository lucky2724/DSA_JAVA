package com.day06hashing;

import java.util.HashMap;

public class HashMapDemo {
	public static void main(String[] args) {
		System.out.println("main method started...");
						
		HashMap<Integer, Integer> hm = new HashMap<>();

		// insert and update - O(1)
		hm.put(3, 1);
		hm.put(1, 1);
		hm.put(2, 1);
		hm.put(2, 2);
	
		System.out.println(hm);

		// get - O(1) use key
		System.out.println(hm.get(3));

		// check - O(1)
		System.out.println(hm.containsKey(2));
		System.out.println(hm.containsKey(6));

		// remove - O(1)
		// System.out.println(hm.remove(1));
		System.out.println(hm.remove(1, 2));

		System.out.println(hm);
	
		// size & empty - O(1)
		System.out.println(hm.size());
		System.out.println(hm.isEmpty());
		
		// Iteration - O(n)
		for (int boom : hm.keySet()) {
			System.out.println(boom + "  ->  " + hm.get(boom));
		}

	}
}
