# smallest-number5829

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

_Description not available._

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-03T05:09:52.430Z  

```java
class Solution {
    public String smallestNumber(int s, int d) {
        // code here
        if(s == 0) {
                   return d == 1 ? "0" : "-1";
               }

               if(s > 9*d) {
                   return "-1";
               }

               int[] num = new int[d];
               s -= 1;

               for(int i=d-1; i>=0; i--) {
                   if(s >= 9) {
                       num[i] = 9;
                       s -= 9;
                   } else {
                       num[i] = s;
                       break;
                   }
               }

               num[0] += 1;

               StringBuilder ans = new StringBuilder();
               for(int n : num) {
                   ans.append(n);
               }

               return ans.toString();
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/smallest-number5829/1)