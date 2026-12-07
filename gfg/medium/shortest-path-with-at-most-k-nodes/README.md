# shortest-path-with-at-most-k-nodes

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

_Description not available._

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-07T16:45:21.867Z  

```java
class Solution {
    public int findCheapestCost(int V, int[][] edges, int src, int dst, int k) {
        // code here
        int unreachable = Integer.MAX_VALUE;
                        int[] cost = new int[V];
                        Arrays.fill(cost, unreachable);
                        cost[src] = 0;

                        for (int step = 0; step <= k; step++) {
                            int[] next = cost.clone();
                            for (int[] edge : edges) {
                                int from = edge[0];
                                int to = edge[1];
                                if (cost[from] != unreachable) {
                                    next[to] = Math.min(next[to], cost[from] + edge[2]);
                                }
                            }
                            cost = next;
                        }
                        return cost[dst] == unreachable ? -1 : cost[dst];
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/shortest-path-with-at-most-k-nodes/1)