package com.subarray;
import java.util.ArrayList;
import java.util.List;

public class Day1_IndexOfSubArrayTarget {
    
    // Non-static method to find the subarray with given sum
    public List<Integer> subarraySum(int[] arr, int target) {
        List<Integer> al = new ArrayList<>();
        int sum = 0;
        int start = 0;

        for (int end = 0; end < arr.length; end++) {
            sum += arr[end];

            while (sum > target && start <= end) {
                sum -= arr[start];
                start++;
            }

            if (sum == target) {
                al.add(start);
                al.add(end);
                return al;
            }
        }

        al.add(-1);
        return al;
    }

    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 7, 5,9,2,10};
        int target = 12;

        // Create an object of the class to call the non-static method
        Day1_IndexOfSubArrayTarget obj = new Day1_IndexOfSubArrayTarget();
        List<Integer> result = obj.subarraySum(arr, target);

        System.out.println(result); // Output: [1, 3]
    }
}
