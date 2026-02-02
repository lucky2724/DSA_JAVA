package com.day31MaxAvgSubArray;

public class Lc643MaxAverageSubArray {
	 public static double findMaxAverage(int[] nums, int k) {
	        int l=0;
	        int sum=0;
	        int maxSum=Integer.MIN_VALUE;

	        for(int i=0;i<nums.length;i++){
	            sum+=nums[i];

	            if (i - l + 1 > k) {
	                sum -= nums[l];
	                l++;
	            }

	            if (i - l + 1 == k) {
	                maxSum = Math.max(maxSum, sum);
	            }
	        }

	        return (double)maxSum/k;
	    }
	public static void main(String[] args) {
		System.out.println("main method started..");

		int[] arr = { 1, 12, -5, -6, 50, 3 };

		int k = 4;

		System.out.println(findMaxAverage(arr,k));
	}
}
