# implement-two-stacks-in-an-array

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

_Description not available._

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-11-30T16:24:32.571Z  

```java
class twoStacks {
    int[] arr = new int[100];
    int size = 100;
    int top1, top2;

   twoStacks() {
       this.top1=-1;
       this.top2=100;
   }

   // Function to push an integer into the stack1.
   void push1(int x) {
       if(top1<top2-1){
          arr[++top1]=x; 
       }
   }

   // Function to push an integer into the stack2.
   void push2(int x) {
       if(top1<top2-1){
           arr[--top2]=x;
       }
   }

   // Function to remove an element from top of the stack1.

   int pop1() {
       if(top1==-1){
           return -1;
       }
       return arr[top1--];
   }        int pop2() {
       if(top2==100){
           return -1;
       }
       return arr[top2++];
   }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/implement-two-stacks-in-an-array/1)