class Solution {
    public int lengthOfLongestSubstring(String s) {
        int left = 0;
        int max =0;
        HashSet<Character> st =new HashSet<>();
        for(int j = 0 ; j < s.length() ; j++) {
            while(st.contains(s.charAt(j))) {
                st.remove(s.charAt(left));
                left++;
            }
            st.add(s.charAt(j));
            max = Math.max(max,j-left + 1);
        }
        return max;
    }
}