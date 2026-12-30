package HashMap;

import java.util.HashSet;
import java.util.Set;

/*
217. Contains Duplicate
Solved
Easy
Topics
premium lock icon
Companies
Given an integer array nums, return true if any value appears at least twice in the array, and return false if every element is distinct.



Example 1:

Input: nums = [1,2,3,1]

Output: true

Explanation:

The element 1 occurs at the indices 0 and 3.

Example 2:

Input: nums = [1,2,3,4]

Output: false

Explanation:

All elements are distinct.

Example 3:

Input: nums = [1,1,1,3,3,4,3,2,4,2]

Output: true



Constraints:

1 <= nums.length <= 105
-109 <= nums[i] <= 109
 */
public class Contains_Duplicate_217 {
    public boolean containsDuplicate(int[] nums) {
        // t.c=O(N)  s.c -O(N)
        // Map<Integer,Integer> mp=new HashMap<>();
        // for(int i=0;i<nums.length;i++){
        //     if(!(mp.containsKey(nums[i]))){
        //         mp.put(nums[i],1);
        //     }else{
        //         mp.put(nums[i],mp.get(nums[i])+1);
        //     }
        // }
        //  int count=2;
        // for(var e:mp.entrySet()){
        //   if(e.getValue() >= count){
        //     return true;
        //   }
        // }
        // return false;



        //using HashSet

// Time	O(n) average
// Space	O(n)
        Set<Integer> set = new HashSet<>();
        for(int e:nums){
            if(set.contains(e)){
                return true;
            }
            set.add(e);
        }

        return false;



        // t.c O(N^2)  s.c-O(1)
        // for(int i=0;i<nums.length;i++){
        //     int count=0;
        //     for(int j=0;j<nums.length;j++){
        //         if(nums[i]==nums[j]){
        //             count++;
        //         }
        //     }

        //     if(count>=2){
        //         return true;
        //     }

        // }
        // return false;
    }

}
