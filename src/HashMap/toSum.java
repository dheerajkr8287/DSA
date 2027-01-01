package HashMap;

import java.util.HashMap;
import java.util.Map;

public class toSum {
    /*
    1. Two Sum
Solved
Easy
Topics
premium lock icon
Companies
Hint
Given an array of integers nums and an integer target, return indices of the two numbers such that they add up to target.

You may assume that each input would have exactly one solution, and you may not use the same element twice.

You can return the answer in any order.



Example 1:

Input: nums = [2,7,11,15], target = 9
Output: [0,1]
Explanation: Because nums[0] + nums[1] == 9, we return [0, 1].
Example 2:

Input: nums = [3,2,4], target = 6
Output: [1,2]
Example 3:

Input: nums = [3,3], target = 6
Output: [0,1]


Constraints:

2 <= nums.length <= 104
-109 <= nums[i] <= 109
-109 <= target <= 109
Only one valid answer exists.


Follow-up: Can you come up with an algorithm that is less than O(n2) time complexity?
     */



        //brute force ----> O(N)^2

        //Time Complexity: O(N^2)
        //Space Complexity: (O(1)
        // public int[] twoSum(int[] nums, int target) {
        //     int arr[]=new int[2];
        //     for(int i=0;i<nums.length;i++){
        //         for(int j=i+1;j<nums.length;j++){
        //             if(nums[i]+nums[j]==target){
        //                 arr[0]=i;
        //                 arr[1]=j;
        //             }
        //         }
        //     }
        //     return arr;
        // }


        //    // return new int[]{}; ==> this is also right
        //     return new int[]{-1,-1};


    public int[] twoSum(int[] nums, int target) {
        int arr[]=new int[2];
        Map<Integer,Integer> mp=new HashMap<>();
        for(int i=0;i<nums.length;i++){
            int reqNo=target-nums[i];
            if(mp.containsKey(reqNo)){
                arr[0]=mp.get(reqNo);
                arr[1]=i;
                return arr;
            }

            mp.put(nums[i],i);
        }
        return new int[]{};

    }


}


/*
Consider this array:
nums = [1, 2, 3, 4, 5, 6, 7, 8]
target = 100


Suppose no pair is found.
- First iteration: HashMap stores 1 element.
- Second iteration: HashMap stores 2 elements.
- Third iteration: HashMap stores 3 elements.
- Eventually: HashMap can store all N elements.

Complexity	Result
Time	(O(N)
Auxiliary Space	(O(N)
*/