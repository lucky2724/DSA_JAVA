package com.day09recursion02;

import java.util.Arrays;

public class ReverseAnArray {
	static void reverse(int[] arr, int l, int r) {
		if (l >= r) {
			return;
		}

		int temp = arr[l];
		arr[l] = arr[r];
		arr[r] = temp;

		reverse(arr, l + 1, r - 1);

	}

	public static void main(String[] args) {
		System.out.println("main method started..");

		int[] arr = { 7, 4, 5, 1, 8 };
		
		System.out.println("Original Array : "+Arrays.toString(arr));
		
		int l=0;
		
		int r=arr.length-1;
		
		reverse(arr,l,r);
		
		System.out.println("Reversed Array : "+Arrays.toString(arr));
	}
}
