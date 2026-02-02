package com.day20threesum;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class BetterApproch {
	public static void main(String[] args) {
		System.out.println("main method started");

		int[] arr = { -1, 0, 1, 2, -1, -4 }; // (-1,0,1),(-1,2,-1)

		Set<List<Integer>> hs = new HashSet<>();

		for (int i = 0; i < arr.length - 2; i++) {
			HashSet<Integer> ss = new HashSet<>();
			for (int j = i + 1; j < arr.length - 1; j++) {
				int k = -(arr[i] + arr[j]);
				if (ss.contains(k)) {
					List<Integer> li = new ArrayList<>();
					li.add(arr[i]);
					li.add(arr[j]);
					li.add(k);

					Collections.sort(li);

					hs.add(li);
				}
				ss.add(arr[j]);
			}
		}
		System.out.println(hs);
	}
}
