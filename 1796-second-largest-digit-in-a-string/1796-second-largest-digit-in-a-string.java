class Solution {
    public int secondHighest(String s) {
        int larg = -1;
        int seclarg = -1;
        for(char ch : s.toCharArray()) {
            if(ch >= 'a' && ch <= 'z') {
                continue;
            }
            int dig = ch - '0';
            if(dig > larg) {
                if(larg != -1) {
                    seclarg = larg;
                }
                larg = dig;
            }
            if(dig > seclarg && dig < larg) {
                seclarg = dig;
            }
        }
        return seclarg;
    }
}