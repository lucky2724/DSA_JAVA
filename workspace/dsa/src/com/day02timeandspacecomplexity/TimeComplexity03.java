package com.day02timeandspacecomplexity;

public class TimeComplexity03 {
	public static void main(String[] args) {
		System.out.println("main method started ");
		// There are three time complexities
		// Big-Oh -> O ==> Worst case
		// Theta -> θ ==> Avg Case
		// Omega -> Ω ==> Best Case

		int a = 45;
		if (a >= 90) {
			System.out.println('A');
		} else if (a >= 80) {
			System.out.println('B');
		} else if (a >= 70) {
			System.out.println('C');
		} else {
			System.out.println('F');
		}
		
		/*
		 if a=42 
		    number of operations 4
		    so TC =O(4) ==>Worst Case
		    
		     if a=95 
		    number of operations 2
		    so TC =Ω(2) ==>Best Case
		    
		     if a=85
		    number of operations 3
		    so TC => θ(3) ==>Average Case
		 */
	}
}
