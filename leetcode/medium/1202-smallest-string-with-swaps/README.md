# Smallest String With Swaps

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

You are given a string `s`, and an array of pairs of indices in the string `pairs` where `pairs[i] = [a, b]` indicates 2 indices(0-indexed) of the string.

You can swap the characters at any pair of indices in the given `pairs`  **any number of times**.

Return the lexicographically smallest string that `s` can be changed to after using the swaps.

 

Original
Java
 **Example 1:** 

```
Input: s = "dcab", pairs = [[0,3],[1,2]]
Output: "bacd"
Explaination: 
Swap s[0] and s[3], s = "bcad"
Swap s[1] and s[2], s = "bacd"

```

 **Example 2:** 

```
Input: s = "dcab", pairs = [[0,3],[1,2],[0,2]]
Output: "abcd"
Explaination: 
Swap s[0] and s[3], s = "bcad"
Swap s[0] and s[2], s = "acbd"
Swap s[1] and s[2], s = "abcd"
```

 **Example 3:** 

```
Input: s = "cba", pairs = [[0,1],[1,2]]
Output: "abc"
Explaination: 
Swap s[0] and s[1], s = "bca"
Swap s[1] and s[2], s = "bac"
Swap s[0] and s[1], s = "abc"

```

 

 **Constraints:** 

- 1 <= s.length <= 10^5
- 0 <= pairs.length <= 10^5
- 0 <= pairs[i][0], pairs[i][1] < s.length
- s only contains lower case English letters.

## Solution

**Language:** Java  
**Runtime:** 41 ms (beats 77.47%)  
**Memory:** 87.8 MB (beats 31.23%)  
**Submitted:** 2026-12-02T14:47:47.250Z  

```java
import java.util.*;

class Solution {
    int[] parent;

    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n = s.length();
        parent = new int[n];

        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }

        for (List<Integer> p : pairs) {
            union(p.get(0), p.get(1));
        }

        Map<Integer, List<Integer>> groups = new HashMap<>();

        for (int i = 0; i < n; i++) {
            int root = find(i);
            groups.computeIfAbsent(root, k -> new ArrayList<>()).add(i);
        }

        char[] ans = s.toCharArray();

        for (List<Integer> idxs : groups.values()) {
            List<Character> chars = new ArrayList<>();

            for (int idx : idxs) {
                chars.add(s.charAt(idx));
            }

            Collections.sort(idxs);
            Collections.sort(chars);

            for (int i = 0; i < idxs.size(); i++) {
                ans[idxs.get(i)] = chars.get(i);
            }
        }

        return new String(ans);
    }

    private int find(int x) {
        if (parent[x] != x) {
            parent[x] = find(parent[x]);
        }
        return parent[x];
    }

    private void union(int a, int b) {
        parent[find(a)] = find(b);
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/smallest-string-with-swaps/)