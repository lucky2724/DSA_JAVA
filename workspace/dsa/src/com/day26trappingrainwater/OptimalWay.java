package com.day26trappingrainwater;

public class OptimalWay {
	public static void main(String[] args) {
		int[] arr = { 3, 0, 1, 0, 4, 0, 2 };

		int left = 0;
		int right = arr.length - 1;

		int leftMax = 0;
		int rightMax = 0;

		int ans = 0;

		while (left < right) {
			leftMax = Math.max(arr[left], leftMax);
			rightMax = Math.max(arr[right], rightMax);

			if (leftMax < rightMax) {
				ans += leftMax - arr[left];
				left++;
			} else {
				ans += rightMax - arr[right];
				right--;
			}
		}

		System.out.println(ans);
	}
}
