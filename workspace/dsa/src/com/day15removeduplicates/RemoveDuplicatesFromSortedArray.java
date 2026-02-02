package com.day15removeduplicates;

public class RemoveDuplicatesFromSortedArray {
	static int countUniques(int arr[]) {
		int i = 0;
		for (int j = 1; j < arr.length; j++) {
			if (arr[i] != arr[j]) {
				i++;
				arr[i] = arr[j];
			}
		}

		return i + 1;
	}

	public static void main(String[] args) {
		System.out.println("main method started");

		int arr[] = { 0, 0, 1, 1, 1, 2, 2, 3, 3, 4 };

		System.out.println(countUniques(arr));
	}
}
