package com.day05arrays;

public class CheckArrayisSortedOrNot {
	static boolean isSorted(int arr[]) {
		for (int i = 0; i < arr.length-1; i++) {
			for (int j = i+1; j < arr.length; j++) {
				if (arr[i] > arr[j]) {
					return false;
				}
			}
		}
		return true;
	}

	public static void main(String[] args) {
		System.out.println("main method started..!");
		int[] arr = { 10, 15, 20, 40,65 };
		
		if(isSorted(arr)) {
			System.out.println("Array is Sorted !!");
		}else {
			System.out.println("Array is not Sorted !!");
		}
	}
}
