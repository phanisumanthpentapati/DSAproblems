# count-numbers-containing-43022

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

_Description not available._

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-05T10:14:14.985Z  

```java
class Solution {
    public static int countNumberswith4(int n) {
        // code here
        int count = 0; 
                // Step 1: Initialize a counter to zero

                for (int i = 1; i <= n; i++) { 
                    // Step 2: Loop through each number from 1 to n
                    String numStr = Integer.toString(i);  
                    // Step 3: Convert the current number to a string

                    if (numStr.contains("4")) {  
                        // Step 4: Check if the string contains the character '4'
                        count++;  
                        // Step 5: If it does, increment the counter
                    }
                }

                return count; 
    }
}

```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/count-numbers-containing-43022/1)