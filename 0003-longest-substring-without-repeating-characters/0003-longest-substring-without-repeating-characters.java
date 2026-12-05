class Solution {
    public int lengthOfLongestSubstring(String s) {
        int max = 0;
        for(int i = 0 ; i < s.length() ; i++) {
            HashSet<Character> st = new HashSet<>();
            for(int j = i ; j < s.length() ; j++) {
                if(!st.contains(s.charAt(j))) {
                    max = Math.max(max,j-i+1);
                }else if(st.contains(s.charAt(j))) {
                    break;
                }
                st.add(s.charAt(j));
            }
        }
        return max;
    }
}