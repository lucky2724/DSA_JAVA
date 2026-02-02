package com.day09recursion02;

public class SumOfArrayElements {
	static int sumOfArrEles(int arr[], int i) {

		if (i == arr.length) {
			return 0;
		}

		return arr[i] + sumOfArrEles(arr, i + 1);

	}

	public static void main(String[] args) {
		System.out.println("main method started..");

		int[] arr = { 1,2,3,4,5,10 };

		System.out.println(sumOfArrEles(arr, 0));

	}
}
