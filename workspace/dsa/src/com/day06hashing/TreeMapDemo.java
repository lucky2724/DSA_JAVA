package com.day06hashing;

import java.util.TreeMap;

public class TreeMapDemo {
	public static void main(String[] args) {
		System.out.println("main method started ..");

		TreeMap<Integer, Integer> tm = new TreeMap<>();

		tm.put(1, 2);
		tm.put(2, 2);
		
		System.out.println(tm);
		
		//same as HASHMAP
	}
}
