# Next Smallest Palindrome

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-red)

## Problem

Given a number, in the form of an array  **arr[]**  containing digits from  **1 to 9** (inclusive). Find the next smallest palindrome strictly larger than the given number.

 **Examples:** 

```
Input: arr[] = [9, 4, 1, 8, 7, 9, 7, 8, 3, 2, 2]
Output: [9, 4, 1, 8, 8, 0, 8, 8, 1, 4, 9]
Explanation: Next smallest palindrome is 9 4 1 8 8 0 8 8 1 4 9.

```

```
Input: arr[] = [2, 3, 5, 4, 5]
Output: [2, 3, 6, 3, 2]
Explanation: Next smallest palindrome is 2 3 6 3 2.

```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-08T12:12:42.573Z  

```java

class Solution {
    public ArrayList<Integer> nextPalindrome(int[] arr) {
        int n = arr.length;

        int[] a = arr.clone();

        // Step 1: Mirror left half to right half
        for (int i = 0; i < n / 2; i++) {
            a[n - 1 - i] = a[i];
        }

        // Step 2: Compare mirrored number with original
        boolean greater = false;

        for (int i = 0; i < n; i++) {
            if (a[i] > arr[i]) {
                greater = true;
                break;
            }
            if (a[i] < arr[i]) {
                break;
            }
        }

        // Step 3: If not greater, increment middle
        if (!greater) {
            int i = (n - 1) / 2;
            int j = n / 2;

            while (i >= 0 && a[i] == 9) {
                a[i] = 0;
                a[j] = 0;
                i--;
                j++;
            }

            if (i >= 0) {
                a[i]++;
                a[j] = a[i];
            } else {
                // All digits were 9
                a = new int[n + 1];
                a[0] = 1;
                a[n] = 1;
            }
        }

        // Step 4: Convert array to ArrayList
        ArrayList<Integer> result = new ArrayList<>();

        for (int digit : a) {
            result.add(digit);
        }

        return result;
    }
}

```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/next-smallest-palindrome4740/1)