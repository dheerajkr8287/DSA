package String;

/*
383. Ransom Note
Solved
Easy
Topics
premium lock icon
Companies
Given two strings ransomNote and magazine, return true if ransomNote can be constructed by using the letters from magazine and false otherwise.

Each letter in magazine can only be used once in ransomNote.



Example 1:

Input: ransomNote = "a", magazine = "b"
Output: false
Example 2:

Input: ransomNote = "aa", magazine = "ab"
Output: false
Example 3:

Input: ransomNote = "aa", magazine = "aab"
Output: true


Constraints:

1 <= ransomNote.length, magazine.length <= 105
ransomNote and magazine consist of lowercase English letters.
 */
public class Ransom_Note_383 {
    //Time	O(n + m)   ,Space	O(1)
    // public boolean canConstruct(String ransomNote, String magazine) {

    //     if(ransomNote.length()>magazine.length()){
    //         return false;
    //     }

    //     Map<Character,Integer> mp1=new HashMap<>();
    //     Map<Character,Integer> mp2=new HashMap<>();



    //     for(int i=0;i<ransomNote.length();i++){
    //         if(!(mp1.containsKey(ransomNote.charAt(i)))){
    //             mp1.put(ransomNote.charAt(i),1);
    //         }else{
    //             mp1.put(ransomNote.charAt(i),mp1.get(ransomNote.charAt(i))+1);
    //         }
    //     }

    //     for(int i=0;i<magazine.length();i++){
    //         if(!(mp2.containsKey(magazine.charAt(i)))){
    //             mp2.put(magazine.charAt(i),1);
    //         }else{
    //             mp2.put(magazine.charAt(i),mp2.get(magazine.charAt(i))+1);
    //         }
    //     }

    //     for(Map.Entry<Character,Integer> e:mp1.entrySet()){
    //         char c=e.getKey();
    //         int need=e.getValue();

    //         if(!mp2.containsKey(c)){
    //             return false;
    //         }

    //         if(mp2.get(c)<need){
    //             return false;
    //         }
    //     }

    //     return true;


    // }


    // a-97, z-122
    //t.c -O(n) , s.c-O(1)
    public boolean canConstruct(String ransomNote, String magazine) {
        int []arr=new int[26];
        for(char ch:ransomNote.toCharArray()){
            arr[ch-'a']++;
        }

        for(char ch:magazine.toCharArray()){
            arr[ch-'a']--;
        }

        for(int i:arr){
            if(i>0){
                return false;
            }
        }

        return true;

    }

}
