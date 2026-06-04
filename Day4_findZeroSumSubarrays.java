package com.subarray;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Day4_findZeroSumSubarrays {
	
	public static void findZeroSumSubarrays(int[] arr) {
		
		Map<Integer, List<Integer>> sumMap= new HashMap<>();
		int sum=0;
		
		sumMap.put(0, new ArrayList<>());
		sumMap.get(0).add(-1);
		
		for(int i=0; i< arr.length ; i++) {
			
			sum= sum + arr[i];
			
			if( sumMap.containsKey(sum)) {
				
				for( int start : sumMap.get(sum)) {
					System.out.println("Subarray from index " + (start + 1) + " to " + i);
				}
			}
			
			sumMap.putIfAbsent(sum, new ArrayList<>());
			sumMap.get(sum).add(i);
			
		}
		
	}
	
	
	public static void main(String[] args) {
		int [] arr= {1,-2,2,3,-3,7,-5};
		 System.out.println("Zero-sum subarrays:");
	        findZeroSumSubarrays(arr);

	}

	
}

