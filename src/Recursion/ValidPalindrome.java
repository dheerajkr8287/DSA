package Recursion;

/*
125. Valid Palindrome
Solved
Easy
Topics
premium lock icon
Companies
A phrase is a palindrome if, after converting all uppercase letters into lowercase letters and removing all non-alphanumeric characters, it reads the same forward and backward. Alphanumeric characters include letters and numbers.

Given a string s, return true if it is a palindrome, or false otherwise.



Example 1:

Input: s = "A man, a plan, a canal: Panama"
Output: true
Explanation: "amanaplanacanalpanama" is a palindrome.
Example 2:

Input: s = "race a car"
Output: false
Explanation: "raceacar" is not a palindrome.
Example 3:

Input: s = " "
Output: true
Explanation: s is an empty string "" after removing non-alphanumeric characters.
Since an empty string reads the same forward and backward, it is a palindrome.


Constraints:

1 <= s.length <= 2 * 105
s consists only of printable ASCII characters.
 */


public class ValidPalindrome {
    class Solution {
//     public boolean isPalindrome(String s) {
//         if(s.isEmpty())return true;

//         int l=0;
//         int m=s.length()-1;

//     while(l<m){

//             while(l<m && !Character.isLetterOrDigit(s.charAt(l))){
//             l++;
//             }

//             while(l<m && !Character.isLetterOrDigit(s.charAt(m))){
//             m--;
//             }

//         char charStart=s.charAt(l);
//         char charEnds=s.charAt(m);


//         if(Character.toLowerCase(charStart)!=Character.toLowerCase(charEnds)){
//             return false;
//         }

//         l++;
//         m--;

//     }

//         return true;






// }

        public boolean isPalindrome(String s) {

            int l=0;
            int r=s.length()-1;



            while(l<r){
                char c1=s.charAt(l);
                if( l<r &&
                        !((c1>='A' && c1<='Z')||
                                (c1>='a' && c1<='z')||
                                (c1>='0' && c1<='9')))
                {
                    l++;
                    continue;
                }


                char c2=s.charAt(r);
                if( l<r &&
                        !((c2>=65 && c2<=90)||
                                (c2>=97 && c2<=122)||
                                (c2>=48 && c2<=57)))
                {
                    r--;
                    continue;
                }


                if(Character.toLowerCase(c1)!=Character.toLowerCase(c2)){
                    return false;
                }

                l++;
                r--;



            }
            return true;

        }




    }


    //using recursion
//    - Time Complexity: O(n)
//- Space Complexity: O(n)
    public boolean isPalindrome(String s) {

        return  helper(s,0,s.length()-1);
    }


    boolean helper(String s,int l,int r){
        if(l>=r) return true;

        if(l<r && !Character.isLetterOrDigit(s.charAt(l))){
            return helper(s,l+1,r);
        }

        if(l<r && !Character.isLetterOrDigit(s.charAt(r))){
            return helper(s,l,r-1);
        }

        if(Character.toLowerCase(s.charAt(l))!=Character.toLowerCase(s.charAt(r))) {
            return false;
        }

        return helper(s,l+1,r-1);

    }


}
