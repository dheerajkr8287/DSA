package Recursion;

public class Fibonacci_Number {

    /*
    Easy
Topics
Companies
The Fibonacci numbers, commonly denoted F(n) form a sequence, called the Fibonacci sequence, such that each number is the sum of the two preceding ones, starting from 0 and 1. That is,

F(0) = 0, F(1) = 1
F(n) = F(n - 1) + F(n - 2), for n > 1.
Given n, calculate F(n).



Example 1:

Input: n = 2
Output: 1
Explanation: F(2) = F(1) + F(0) = 1 + 0 = 1.
Example 2:

Input: n = 3
Output: 2
Explanation: F(3) = F(2) + F(1) = 1 + 1 = 2.
Example 3:

Input: n = 4
Output: 3
Explanation: F(4) = F(3) + F(2) = 2 + 1 = 3.


Constraints:

0 <= n <= 30
     */

    class Solution {
        public int fib(int n) {


            // using loop-O(N)
            // if(n==0)return 0;
            // if(n==1) return 1;
            // int first=0;
            // int second=1;
            // int next=0;

            // for(int i=2;i<=n;i++){
            //      next=first+second;
            //     first=second;
            //     second=next;
            // }

            // return next;



            //using recursion  -
            if(n<=1)return n;
            int last=fib(n-1);
            int slast=fib(n-2);

            return last+slast;
        }
    }



/*
Form the recurrence relation
Your code makes two recursive calls:
fib(n - 1);
fib(n - 2);


Therefore:

T(n)=T(n-1)+T(n-2)+O(1)


Solving this recurrence gives:

T(n)=O(2^n)}


s.c-> Remember: recursive calls use the call stack.

The maximum recursion depth is proportional to N.

Even though two recursive calls are made, they are not both active at the same time. Java evaluates the first call, returns, and then evaluates the second.

Therefore:S(n)=O(n)}
*/
}
