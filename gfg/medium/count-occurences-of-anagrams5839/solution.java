class Solution {

    int search(String pat, String txt) {
        // code here
        int ctr=0;
                int[] tfreq=new int[26];
                int[] pfreq=new int[26];
                int m=pat.length();
                for(int i=0;i<m;i++)
                {
                    char c=pat.charAt(i);
                    pfreq[c-97]++;
                }
                int n=txt.length();
                for(int i=0;i<m;i++)
                {
                     char c=txt.charAt(i);
                    tfreq[c-97]++;
                }
                if(Arrays.equals(tfreq,pfreq))
                  ctr++;
                 for(int i=1;i<n-m+1;i++)
                 {
                     int remove=txt.charAt(i-1)-97;
                     int add=txt.charAt(i+m-1)-97;
                     tfreq[remove]--;
                     tfreq[add]++;
                     if(Arrays.equals(tfreq,pfreq))
                         ctr++;
                 }
                 return ctr;
    }
}