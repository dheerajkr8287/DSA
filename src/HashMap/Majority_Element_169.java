package HashMap;
/*
169. Majority Element
Solved
Easy
Topics
premium lock icon
Companies
Given an array nums of size n, return the majority element.

The majority element is the element that appears more than ⌊n / 2⌋ times. You may assume that the majority element always exists in the array.



Example 1:

Input: nums = [3,2,3]
Output: 3
Example 2:

Input: nums = [2,2,1,1,1,2,2]
Output: 2


Constraints:

n == nums.length
1 <= n <= 5 * 104
-109 <= nums[i] <= 109
The input is generated such that a majority element will exist in the array.


Follow-up: Could you solve the problem in linear time and in O(1) space?
 */
public class Majority_Element_169 {
    // public int majorityElement(int[] nums) {
    //     //Time Complexity:O(n)
    //     //Space Complexity:O(n)
    //     int max=0;
    //     int ans=nums[0];
    //     int n=nums.length;

    //     Map<Integer,Integer> mp=new HashMap<>();
    //     for(int i=0;i<n;i++){
    //         if(!(mp.containsKey(nums[i]))){
    //             mp.put(nums[i],1);
    //         }else{
    //             mp.put(nums[i],mp.get(nums[i])+1);
    //         }
    //     }

    //     for(var e:mp.entrySet()){
    //         if(e.getValue()>max){
    //             max=e.getValue();
    //             ans=e.getKey();
    //         }
    //     }

    //     if(max>n/2){
    //         return ans;
    //     }



    // return -1;

    // }


    //by using the Boyer-Moore Voting Algorithm
    public int majorityElement(int[] nums) {
        int candidate=0;
        int count=0;
        for(int i=0;i<nums.length;i++){
            if(count==0){
                candidate=nums[i];

            }

            if(candidate==nums[i]){
                count++;
            }else{
                count--;
            }
        }
        return candidate;
    }

}


/*
We maintain two variables:
1. candidate → Current potential majority element.
2. count → Its voting strength.

Rules:
- If count == 0, select the current element as the candidate.
- If the current element equals the candidate, increase count.
- Otherwise, decrease count.

In simple words:
- Same element = +1 vote.
- Different element = -1 vote.
- When votes become zero, choose a new candidate.


Why does this algorithm work?
Imagine every majority element gets paired against a different element.

For example:
[2, 2, 1, 1, 1, 2, 2]


The majority element 2 appears 4 times, while other elements together appear 3 times.

Even if we cancel one majority element against one non-majority element repeatedly, at least one 2 remains.

That's the central intuition behind Boyer-Moore.

Complexity	Value	Reason
Time	O(n)	One traversal
Space	O(1)	Only two variables


*/