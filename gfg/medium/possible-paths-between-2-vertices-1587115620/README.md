# possible-paths-between-2-vertices-1587115620

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

_Description not available._

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-11-30T16:27:26.527Z  

```java
class Solution {
    public int countPaths(ArrayList<ArrayList<Integer>> adj, int u, int v) {
        // code here
         final int MOD = 1_000_000_007;

              int V = adj.size();



              int[] indegree = new int[V];

              long[] dp = new long[V];



              // Calculate indegree

              for (int i = 0; i < V; i++) {

                  for (int node : adj.get(i)) {

                      indegree[node]++;

                  }

              }



              // Topological sort using BFS

              Queue<Integer> q = new LinkedList<>();

              for (int i = 0; i < V; i++) {

                  if (indegree[i] == 0) {

                      q.add(i);

                  }

              }



              dp[u] = 1;



              while (!q.isEmpty()) {

                  int node = q.poll();



                  for (int next : adj.get(node)) {

                      dp[next] = (dp[next] + dp[node]) % MOD;



                      indegree[next]--;



                      if (indegree[next] == 0) {

                          q.add(next);

                      }

                  }

              }



              return (int) dp[v];
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/possible-paths-between-2-vertices-1587115620/1)