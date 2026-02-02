package com.day21threesum;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class OptimalApproch {
	public static void main(String[] args) {
		System.out.println("main method started");
		int[] arr = { -1, 0, 1, 2, -1, -4 }; 

		int n = arr.length;

		Set<List<Integer>> result = new HashSet<>();

		Arrays.sort(arr);

		for (int i = 0; i < n - 2; i++) {
			int j = i + 1;
			int k = n - 1;

			while (j < k) {
				int sum = arr[i] + arr[j] + arr[k];

				if (sum < 0) {
					j++;
				} else if (sum > 0) {
					k--;
				} else {
					List<Integer> ans = new ArrayList<>();
					ans.add(arr[i]);
					ans.add(arr[j]);
					ans.add(arr[k]);

					result.add(ans);
					j++;
					k--;

					while (j < k && arr[j - 1] == arr[j]) {
						j++;
					}

					while (j < k && arr[k - 1] == arr[k]) {
						k--;
					}
				}
			}
		}
		System.out.println(result);
	}
}
