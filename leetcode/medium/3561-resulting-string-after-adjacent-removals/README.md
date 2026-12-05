# Resulting String After Adjacent Removals

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

You are given a string `s` consisting of lowercase English letters.

You  **must**  repeatedly perform the following operation while the string `s` has  **at least**  two  **consecutive** characters:

- Remove the leftmost pair of adjacent characters in the string that are consecutive in the alphabet, in either order (e.g., 'a' and 'b', or 'b' and 'a').
- Shift the remaining characters to the left to fill the gap.

Return the resulting string after no more operations can be performed.

 **Note:**  Consider the alphabet as circular, thus `'a'` and `'z'` are consecutive.

 

Original
Java
 **Example 1:** 

 **Input:**  s = "abc"

 **Output:**  "c"

 **Explanation:** 

- Remove "ab" from the string, leaving "c" as the remaining string.
- No further operations are possible. Thus, the resulting string after all possible removals is "c".

 **Example 2:** 

 **Input:**  s = "adcb"

 **Output:**  ""

 **Explanation:** 

- Remove "dc" from the string, leaving "ab" as the remaining string.
- Remove "ab" from the string, leaving "" as the remaining string.
- No further operations are possible. Thus, the resulting string after all possible removals is "".

 **Example 3:** 

 **Input:**  s = "zadb"

 **Output:**  "db"

 **Explanation:** 

- Remove "za" from the string, leaving "db" as the remaining string.
- No further operations are possible. Thus, the resulting string after all possible removals is "db".

 

 **Constraints:** 

- 1 <= s.length <= 105
- s consists only of lowercase English letters.

## Solution

**Language:** Java  
**Runtime:** 216 ms (beats 49.54%)  
**Memory:** 47.5 MB (beats 86.24%)  
**Submitted:** 2026-12-05T10:11:34.347Z  

```java
class Solution {
    public String resultingString(String s) {

        Stack<Character> stack = new Stack<>();

        for(int i = 0; i<s.length(); i++){

            char ch = s.charAt(i);

            if(stack.empty()) {
                stack.push(ch);
                continue;
            }

            int value = (ch - '0') - (stack.peek() - '0');
            if(value == 1 || value == -1 || Math.abs(value) == 25) stack.pop();

            else stack.push(ch);
        }

        StringBuilder sb = new StringBuilder();

        for (char ch : stack) sb.append(ch);

        return sb.toString();
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/resulting-string-after-adjacent-removals/)