class Solution {
    public int findMaxDiff(int[] arr) {
        // code here
        int n = arr.length;
               int[] ls = new int[n]; 
               int[] rs = new int[n]; 

               Stack<Integer> st = new Stack<>();

               for (int i=0;i<n;i++)
               {
                   while (!st.isEmpty() && st.peek() >= arr[i]) 
                       st.pop();
                   if(st.isEmpty()) ls[i]=0;
                   else 
                       ls[i]=st.peek();

                   st.push(arr[i]);
               }

               st.clear();

               for (int i=n-1;i>=0;i--)
               {
                   while (!st.isEmpty() && st.peek() >= arr[i]) 
                       st.pop();

                   if(st.isEmpty()) rs[i]=0;
                   else 
                       rs[i]=st.peek(); 

                   st.push(arr[i]);
               }

               int maxDiff = 0;
               for (int i = 0; i < n; i++) 
                   maxDiff = Math.max(maxDiff, Math.abs(ls[i] - rs[i]));

               return maxDiff;
    }
}