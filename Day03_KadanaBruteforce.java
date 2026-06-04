package com.subarray;

public class Day3_KadanaBruteforce {

	private static void maxSubArraySumBrute(int[] arr) {
		int maxSum= Integer.MIN_VALUE;
		int start=0; int end=0;
		for(int i=0; i<arr.length; i++) {
			int currentSum=0;
			
			for( int j=i; j<arr.length; j++) {
				
				currentSum= currentSum +arr[j];
				if(currentSum > maxSum) {
					
					maxSum=currentSum;
					start=i;
					end=j;
					
				}
					
			}
		}
		//print result
		 System.out.println("Maximum Subarray Sum: " + maxSum);
	        System.out.print("Subarray Elements: ");
	        for (int i = start; i <= end; i++) {
	            System.out.print(arr[i] + " ");
	        }
	        System.out.println("\n");
	    }

	public static void main(String[] args) {
		int [] arr= {1,-2,3,7,-5};
		maxSubArraySumBrute(arr);

	}

	
}
