# frequency-of-array-elements-1587115620

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

_Description not available._

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-02T14:49:05.538Z  

```java
class Solution {
    public ArrayList<Integer> frequencyCount(int[] arr) {
        // code here
        Map<Integer,Integer>map=new HashMap<>();
              ArrayList<Integer>al=new ArrayList<>();
              for(int x:arr){
                  map.put(x,map.getOrDefault(x,0)+1);
              }
             for(int i=1;i<=arr.length;i++){
                 if(!(map.containsKey(i))){
                     map.put(i,0);
                 }
             }

             //al.add(map.values());
             for(int x:map.values()){
                 al.add(x);
             }
             return al;
    }
}

```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/frequency-of-array-elements-1587115620/1)