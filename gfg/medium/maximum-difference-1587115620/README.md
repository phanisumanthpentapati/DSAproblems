# maximum-difference-1587115620

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

_Description not available._

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-07T16:44:04.984Z  

```java
class Solution {
    public int findMaxDiff(int[] arr) {
        // code here
        int n = arr.length;
               int[] ls = new int[n]; 
               int[] rs = new int[n]; 

               Stack<Integer> st = new Stack<>();

               for (int i=0;i<n;i++)
               {
                   while (!st.isEmpty() && st.peek() >= arr[i]) 
                       st.pop();
                   if(st.isEmpty()) ls[i]=0;
                   else 
                       ls[i]=st.peek();

                   st.push(arr[i]);
               }

               st.clear();

               for (int i=n-1;i>=0;i--)
               {
                   while (!st.isEmpty() && st.peek() >= arr[i]) 
                       st.pop();

                   if(st.isEmpty()) rs[i]=0;
                   else 
                       rs[i]=st.peek(); 

                   st.push(arr[i]);
               }

               int maxDiff = 0;
               for (int i = 0; i < n; i++) 
                   maxDiff = Math.max(maxDiff, Math.abs(ls[i] - rs[i]));

               return maxDiff;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/maximum-difference-1587115620/1)