class Solution {
    public int minBitFlips(int start, int goal) {
        int ans = start ^ goal;
            String a = "";
            while(ans > 0) {
                if(ans%2 ==1) {
                    a+="1";
                }else {
                    a += "0";
                }
                ans/=2;
            }
            int cnt =0;
            for(int i = 0 ; i < a.length() ; i++) {
                if(a.charAt(i) == '1') {
                    cnt++;
                }
            }
        return cnt;
    }
}