package com.day25TwopointersProblems;

public class Lc26RemoveDuplicateFromSortedArray {
	static int removedup(int[] arr) {
		int j = 0;

		for (int i = 1; i < arr.length; i++) {
			if (arr[j] != arr[i]) {
				j++;
				arr[j] = arr[i];
			}
		}

		return j + 1;
	}

	public static void main(String[] args) {
		int[] arr = { 0, 0, 1, 1, 1, 2, 2, 3, 3, 4
				};

		System.out.println(removedup(arr));
	}
}
