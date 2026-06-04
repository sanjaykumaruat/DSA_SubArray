package com.subarray;

import java.util.Arrays;

public class Day6_ProductExceptSelfSimple {

	public static int[] ProdctExceptSelf(int[] nums) {

		int n = nums.length;
		int[] left = new int[n];
		int[] right = new int[n];
		int[] result = new int[n];

		left[0] = 1;
		for (int i = 1; i < n; i++) {
			left[i] = nums[i - 1] * left[i - 1];
		}

		right[n - 1] = 1;
		for (int i = n - 2; i >= 0; i--) {
			right[i] = nums[i + 1] * right[i + 1];
		}

		// multiply left and right for final result
		for (int i = 0; i < n; i++) {
			result[i] = left[i] * right[i];
		}

		return result;

	}

	public static void main(String[] args) {
		int[] nums = { 1, 2, 3, 4 };

		int[] result = ProdctExceptSelf(nums);
		System.out.println(" product except self" + Arrays.toString(result));

	}

}
