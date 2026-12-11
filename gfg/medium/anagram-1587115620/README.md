# anagram-1587115620

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

_Description not available._

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-11T16:52:31.261Z  

```java
class Solution {
    public static boolean areAnagrams(String s1, String s2) {
        // code here
        if(s1.length()!=s2.length()) return false;
             int[] arr=new int[26];
             for(int i=0;i<s1.length();i++){
                 arr[s1.charAt(i)-'a']+=1;
                 arr[s2.charAt(i)-'a']-=1;
             }
             for(int i=0;i<26;i++){
                 if(arr[i]!=0) return false;
             }
             return true;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/anagram-1587115620/1)