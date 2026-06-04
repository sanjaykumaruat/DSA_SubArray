package com.subarray;

import java.util.Arrays;

public class Day2_TwoSum {
	
	public static int[] TwoSumMethod(int[] arr, int target) {
		int[] ans = new int[2];
		ans[0] = ans[1] = -1;
		int n = arr.length;

		for (int i = 0; i < n; i++) {
			for (int j = i + 1; j < n; j++) {

				if (arr[i] + arr[j] == target) {
					ans[0] = i;
					ans[1] = j;
					return ans;

				}
			}
		}

		return ans;
	}

	
	public static void main(String[] args) {

		int[] arr = { 1, 2, 3, 7, 5 };
		int target = 10;

		int[] resultBrute = TwoSumMethod(arr, target);
		System.out.println("index are" + Arrays.toString(resultBrute) );

	}
}
	

//out put [1,2]
