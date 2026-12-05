class Solution {
    public int lengthOfLongestSubstring(String s) {
        int max = 0;
        for(int i = 0 ; i < s.length() ; i++) {
            HashMap<Character,Integer> st = new HashMap<>();
            for(int j = i; j < s.length() ; j++) {
               
                if(!st.containsKey(s.charAt(j))) {
                    max = Math.max(max,j-i+1);

                }else{
                    break;
       }
                st.put(s.charAt(j),j);
                 
                
            }
        }
        return max;

        // for(int i = 0 ; i < s.length() ; i++) {

        }
    }
