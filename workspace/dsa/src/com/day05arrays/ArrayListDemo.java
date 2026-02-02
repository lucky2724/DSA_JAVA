package com.day05arrays;

import java.util.ArrayList;

public class ArrayListDemo {
	public static void main(String[] args) {
		System.out.println("main method started..!!");

		ArrayList<Integer> arr = new ArrayList<>();

		arr.add(10);
		arr.add(20);
		arr.add(30);
		
		System.out.println(arr.get(0));
		System.out.println(arr.get(2));
		System.out.println(arr.get(1));
		
		System.out.println(arr.remove(1));
		
		System.out.println(arr);
	}
}
