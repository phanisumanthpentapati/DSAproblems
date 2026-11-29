# smallest-positive-missing-number-1587115621

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

_Description not available._

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-11-29T09:45:41.969Z  

```java
class Solution {
    public int missingNumber(int[] arr) {
        // code here
        int n=arr.length;
                HashSet<Integer> set=new HashSet<>();
                for(int num:arr){
                    if(num>0){
                        set.add(num);
                    }
                }
                int i=1;
                while(set.contains(i)){
                    i++;
                }
                return i;
    }
}

```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/smallest-positive-missing-number-1587115621/1)