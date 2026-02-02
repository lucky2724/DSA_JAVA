package com.day19threesum;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class ThreeSum {
	public static void main(String[] args) {
		System.out.println("main method started..");

		int arr[] = { -1, 0, 1, 2, -1, 4 };

		Set<List<Integer>> ans = new HashSet<>();

		for (int i = 0; i < arr.length - 2; i++) {
			for (int j = i + 1; j < arr.length - 1; j++) {
				for (int k = j + 1; k < arr.length; k++) {
					if (arr[i] + arr[j] + arr[k] == 0) {
						List<Integer> curAns = new ArrayList<>();
						curAns.add(arr[i]);
						curAns.add(arr[j]);
						curAns.add(arr[k]);

						Collections.sort(curAns);
						ans.add(curAns);
					}
				}
			}
		}

		System.out.println(ans);
	}
}
