package com.day08recursion;

public class SumOfFirstNnaturalNums {
	static int sum(int n) {
		if(n==0) {
			return 0;
		}
		
		return n+sum(n-1);
		
	}
	public static void main(String[] args) {
		System.out.println("main method started...!!");
		
		int n=10;
		
		System.out.println(sum(n));
	}
}
