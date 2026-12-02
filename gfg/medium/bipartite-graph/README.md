# bipartite-graph

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

_Description not available._

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-02T14:50:43.552Z  

```java
class Solution {
    public boolean isBipartite(ArrayList<ArrayList<Integer>> adj) {
        // code here
        int V = adj.size();
               int[] color = new int[V];
               Arrays.fill(color,-1);
               Queue<Integer> q = new LinkedList<>();

               q.offer(0);
               color[0]=1;

               while(!q.isEmpty()){
                   int curr = q.poll();
                   int prev = color[curr];
                   for(int neigh : adj.get(curr)){
                       if(color[neigh]==-1){
                           color[neigh]=(prev+1)%2;
                           q.offer(neigh);
                       }else if(color[neigh]==prev){
                           return false;
                       }
                   }
               }

               return true;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/bipartite-graph/1)