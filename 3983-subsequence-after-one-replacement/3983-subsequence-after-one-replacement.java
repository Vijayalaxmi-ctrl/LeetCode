class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        if(s.length() > t.length()) {
            return false;
        }
       int i = 0; 
       int j = 0;
       int cnt = 0;
       while(i < t.length()) {
        char a = t.charAt(i);
        
        int newCnt = cnt;

        if(cnt < s.length() && s.charAt(cnt) == a) {
            newCnt = cnt + 1;
        }

        if(j < s.length()) {
            newCnt = Math.max(newCnt, j+1);
        }

        if(j < s.length() && s.charAt(j) == a) {
            j++;
        }

        cnt = newCnt;
        i++;

       }

    return j == s.length() || cnt == s.length();
}
}
