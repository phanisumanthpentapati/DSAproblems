class Solution {
    public String removeUtil(String s) {
        // code here
        String result = removeDuplicates(s);

               if (result.equals(s)) {
                   return result;
               }

               return removeUtil(result);
           }

           private String removeDuplicates(String s) {
               StringBuilder sb = new StringBuilder();

               int i = 0;
               while (i < s.length()) {
                   int j = i + 1;

                   while (j < s.length() && s.charAt(i) == s.charAt(j)) {
                       j++;
                   }

                   if (j - i == 1) {
                       sb.append(s.charAt(i));
                   }

                   i = j;
               }

               return sb.toString();
    }
}