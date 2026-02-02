package com.day02timeandspacecomplexity;

import java.util.Scanner;

public class TimeComplexity04 {
	public static void main(String[] args) {
		System.out.println("main method started..");
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();

		for (int i = 1; i <= n; i++) {
			System.out.println(i);
		}

		// Here Tc is O(3*n+2)
		// You can exclude constant values ex:1,2,32,2
		// so 3 and 2 is excluded
		// The time complexity of given program is ==> O(n)

		for (int i = 0; i <= n; i++) {
			for (int j = 0; j <= n; j++) {
				System.out.println(j);
			}
		}

		// here 2 loops\
		// n*n =n^2
		// You can exclude lower Tc
		// so ==> O(n^2)

		sc.close();
	}
}
