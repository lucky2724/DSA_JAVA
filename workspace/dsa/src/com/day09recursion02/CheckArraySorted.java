package com.day09recursion02;

public class CheckArraySorted {
	static boolean isSorted(int arr[], int i) {

		if (arr.length == 1) {
			return true;
		}
		
		if (arr[i] > arr[i + 1]) {
			return false;
		}

		if (i == arr.length - 2) {
			return true;
		}

		return isSorted(arr, i + 1);
	}

	public static void main(String[] args) {
		System.out.println("main method started..");

		int arr[] = {1,2,3,4, };

		System.out.println(isSorted(arr, 0));

		if (isSorted(arr, 0)) {
			System.out.println("Array is Sorted !!");
		} else {
			System.out.println("Array is not Sorted !!");
		}
	}
}
