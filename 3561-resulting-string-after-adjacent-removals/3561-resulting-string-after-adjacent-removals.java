class Solution {
    public String resultingString(String s) {
        Stack<Character> st = new Stack<>();
    
        for(int i  = 0 ; i < s.length() ; i++) {
            
            if(!st.isEmpty() && 
            ((st.peek() == s.charAt(i) - 1) || 
            (st.peek() == s.charAt(i) + 1) || 
            (st.peek()=='a' && s.charAt(i) == 'z' ) ||
            (st.peek()=='z' && s.charAt(i) == 'a' ))) {
                st.pop();
                continue;
            }
            else {
                st.push(s.charAt(i));
            }
        }

        StringBuilder str = new StringBuilder();
        for(char ele : st) {
            str.append(ele);
        }
        return str.toString();
    }
}