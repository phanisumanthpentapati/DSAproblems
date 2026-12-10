# recursively-remove-all-adjacent-duplicates0744

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

_Description not available._

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-10T15:09:39.824Z  

```java
class Solution {
    public String removeUtil(String s) {
        // code here
        String result = removeDuplicates(s);

               if (result.equals(s)) {
                   return result;
               }

               return removeUtil(result);
           }

           private String removeDuplicates(String s) {
               StringBuilder sb = new StringBuilder();

               int i = 0;
               while (i < s.length()) {
                   int j = i + 1;

                   while (j < s.length() && s.charAt(i) == s.charAt(j)) {
                       j++;
                   }

                   if (j - i == 1) {
                       sb.append(s.charAt(i));
                   }

                   i = j;
               }

               return sb.toString();
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/recursively-remove-all-adjacent-duplicates0744/1)