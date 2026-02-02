package com.day05arrays;

public class SumOfAnArray {
	public static void main(String[] args) {
		System.out.println("main method started!!");

		int[] arr = { 10, 20, 30, 40, 50 };

		int sum = 0;

		for (int i = 0; i < arr.length; i++) {
			sum += arr[i];
		}
		
		System.out.println("Sum of an Array : "+sum);
	}
}
