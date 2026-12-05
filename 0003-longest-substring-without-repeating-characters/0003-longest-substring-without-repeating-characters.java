class Solution {
    public int lengthOfLongestSubstring(String s) {
        int left = 0;
        int max = 0;
        Set<Character> st = new HashSet<>();
        for(int i = 0 ; i < s.length() ; i++) {
            char ch = s.charAt(i);
             while(st.contains(ch)) {
                st.remove(s.charAt(left));
                left++;
            }
          
            st.add(ch);
            max = Math.max(max,i - left + 1);
                
           
        }
        return max;
    }
}