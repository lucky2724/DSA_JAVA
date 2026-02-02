package com.day02timeandspacecomplexity;

public class Spacecomplexity {
	public static void main(String[] args) {
		System.out.println("main method started !!");
		/*
		 Space complexity can be two types
		 	-Auxilary SC ->the amount of space you initilised in the code
		 	-Input Sc   -> Question space
		 	
		 	Ex:
		 		int sum(a,b){
		 			int c=a+b;
		 		}
		 		
		 		a,b --> Input Space
		 		c   --> Auxilary Space
		 		
		 		==> All premitive data type o(1) Space complexity..!!
		 		
		 		O(1) + O(1) ==> O(1)  
		 		   
		 		   
		 		int arr[] = new int[n];
		 			--> O(n)
		 			
		 		int arr[][] = new int[n][m];
		 		
		 			--> O(n^2)
		 			
		 		O(N) + O(1) ==> O(N) SC
		 		
		 		O(N) + O(M) ==> O(N+M)
		 		
		 		O(N) + O(logn) ==> O(Nlogn)
		 */
	}
}
