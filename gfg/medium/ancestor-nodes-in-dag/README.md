# ancestor-nodes-in-dag

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

_Description not available._

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-06T16:31:33.136Z  

```java
class Solution {
    public ArrayList<ArrayList<Integer>> findAncestors(
        ArrayList<ArrayList<Integer>> adj) {
        // Code here
        int V = adj.size();

               ArrayList<ArrayList<Integer>> ans = new ArrayList<>();

               for (int i = 0; i < V; i++) {
                   ans.add(new ArrayList<>());
               }

               for (int i = 0; i < V; i++) {

                   boolean[] visited = new boolean[V];

                   dfs(i, adj, visited);

                   for (int j = 0; j < V; j++) {

                       if (j != i && visited[j]) {
                           ans.get(j).add(i);
                       }
                   }
               }
               return ans;
                  }

                  private void dfs(int node,
                                   ArrayList<ArrayList<Integer>> adj,
                                   boolean[] visited) {

                      visited[node] = true;

                      for (int neighbor : adj.get(node)) {

                          if (!visited[neighbor]) {
                              dfs(neighbor, adj, visited);
                          }
                      }
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/ancestor-nodes-in-dag/1)