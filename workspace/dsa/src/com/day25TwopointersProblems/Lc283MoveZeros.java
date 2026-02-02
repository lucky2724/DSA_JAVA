package com.day25TwopointersProblems;

import java.util.Arrays;

public class Lc283MoveZeros {

	static void moveZeros(int[] arr) {
		int j = 0;
		for (int i = 0; i < arr.length; i++) {
			if (arr[i] != 0) {
				int temp = arr[i];
				arr[i] = arr[j];
				arr[j] = temp;
				j++;
			}
		}
	}

	public static void main(String[] args) {
		int[] arr = { 0, 1, 0, 2, 4 };
		
		moveZeros(arr);
		
		System.out.println(Arrays.toString(arr));
	}
}
