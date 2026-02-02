package com.day33MaxConsecutiveOnes;

public class Lc1493LongestSubarrayof1sAfterDeletingOneElement {
	public static int longestSubarray(int[] nums) {
		int l = 0;
		int ans = 0;
		int temp = 0;

		for (int i = 0; i < nums.length; i++) {
			if (nums[i] == 0) {
				temp++;
			}
			while (temp > 1) {
				if (nums[l] == 0) {
					temp--;
				}
				l++;
			}
			ans = Math.max(ans, i - l);
		}
		return ans;
	}

	public static void main(String[] args) {
		int[] arr = { 0, 1, 1, 1, 0, 1, 1, 0, 1 };

		System.out.println(longestSubarray(arr));
	}
}
