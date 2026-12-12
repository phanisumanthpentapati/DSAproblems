# merge-sort

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

_Description not available._

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-12T16:28:24.344Z  

```java
class Solution {
    public void mergeSort(int arr[], int l, int r) {
        // code here
        if (l >= r) return;

               int m = (l + r) / 2;
               mergeSort(arr, l, m);
               mergeSort(arr, m + 1, r);

               int[] temp = new int[r - l + 1];
               int i = l, j = m + 1, k = 0;

               while (i <= m && j <= r)
                   temp[k++] = arr[i] <= arr[j] ? arr[i++] : arr[j++];

               while (i <= m) temp[k++] = arr[i++];
               while (j <= r) temp[k++] = arr[j++];

               for (i = 0; i < temp.length; i++)
                   arr[l + i] = temp[i];
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/merge-sort/1)