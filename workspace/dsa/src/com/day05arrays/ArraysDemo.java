package com.day05arrays;

public class ArraysDemo {
	public static void main(String[] args) {
		System.out.println("main method started !!");
		int arr[] = { 10, 20, 30, 40, 50, 60 };

		System.out.println(arr[0]);
		System.out.println(arr[1]);
		System.out.println(arr[2]);
		System.out.println(arr[3]);
		System.out.println(arr[4]);
		arr[5] = 0;
		arr[5] = 1000;
		System.out.println(arr[5]);

		System.out.println("Sum : " + (arr[1] + arr[2] + arr[3]));
		
		System.out.println("length of an array : "+arr.length);
	}
}
