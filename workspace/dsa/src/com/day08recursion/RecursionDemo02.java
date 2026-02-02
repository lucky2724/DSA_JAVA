package com.day08recursion;

public class RecursionDemo02 {
	static void a1(int n) {
		if(n<0){
			return;
		}
		
		System.out.println(n);
		
		n--;
		
		a1(n);
	}

	public static void main(String[] args) {
		System.out.println("main method strted..");
		
		int n=10;
		a1(n);
	}
}
