package com.day10SelectionSort;

import java.util.Arrays;

public class SelectionSortpractice03 {
	public static void main(String[] args) {
		System.out.println("main method started..");

		int arr[] = { 7, 1, 3, 2, 9, 4, 0 ,6};

		for (int i = 0; i < arr.length - 1; i++) {
			int mini = i;
			for (int j = i + 1; j < arr.length; j++) {
				if (arr[j] < arr[mini]) {
					mini = j;
				}
			}
			int temp = arr[i];
			arr[i] = arr[mini];
			arr[mini] = temp;
		}
		
		System.out.println(Arrays.toString(arr));
	}
}
