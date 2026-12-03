class Solution {
    public String smallestNumber(int s, int d) {
        // code here
        if(s == 0) {
                   return d == 1 ? "0" : "-1";
               }

               if(s > 9*d) {
                   return "-1";
               }

               int[] num = new int[d];
               s -= 1;

               for(int i=d-1; i>=0; i--) {
                   if(s >= 9) {
                       num[i] = 9;
                       s -= 9;
                   } else {
                       num[i] = s;
                       break;
                   }
               }

               num[0] += 1;

               StringBuilder ans = new StringBuilder();
               for(int n : num) {
                   ans.append(n);
               }

               return ans.toString();
    }
}