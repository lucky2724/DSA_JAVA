package com.day05arrays;

public class CheckArraySortedorNot2way {
	static boolean isSorted(int arr[]) {

		for (int i = 0; i < arr.length - 1; i++) {
			if (arr[i] > arr[i + 1]) {
				return false;
			}
		}
		return true;
	}

	public static void main(String[] args) {
		System.out.println("main method started..!");
		int[] arr = { 10, 15, 20,12, 40, 65 };

		if (isSorted(arr)) {
			System.out.println("Array is Sorted !!");
		} else {
			System.out.println("Array is not Sorted !!");
		}
		
		//System.out.println(Integer.toBinaryString(89));
	}
}
