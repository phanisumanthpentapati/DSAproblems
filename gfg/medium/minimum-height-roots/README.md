# minimum-height-roots

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

_Description not available._

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-12T16:29:36.210Z  

```java
class Solution {
    public ArrayList<Integer> minHeightRoot(ArrayList<ArrayList<Integer>> adj) {
        // Code here
        int v = adj.size();

             ArrayList<Integer> result = new ArrayList<>();

             if (v == 1) {
                 result.add(0);
                 return result;
             }

             int[] degree = new int[v];
             Queue<Integer> queue = new LinkedList<>();

             for (int i = 0; i < v; i++) {
                 degree[i] = adj.get(i).size();

                 if (degree[i] == 1) {
                     queue.offer(i);
                 }
             }

             int remaining = v;

             while (remaining > 2) {
                 int size = queue.size();
                 remaining -= size;

                 for (int i = 0; i < size; i++) {
                     int node = queue.poll();

                     for (int neighbour : adj.get(node)) {
                         degree[neighbour]--;

                         if (degree[neighbour] == 1) {
                             queue.offer(neighbour);
                         }
                     }
                 }
             }

             while (!queue.isEmpty()) {
                 result.add(queue.poll());
             }

             return result;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/minimum-height-roots/1)