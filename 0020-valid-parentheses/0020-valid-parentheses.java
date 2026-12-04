class Solution {
    public boolean isValid(String s) {
        HashMap<Character,Character> mpp = new HashMap<>();
        mpp.put('}','{');
        mpp.put(')','(');
        mpp.put(']','[');
        Stack<Character> st = new Stack<>();

        for(int i = 0 ; i < s.length() ; i++) {
            char ch = s.charAt(i);
            if(ch == '{' || ch == '(' || ch == '[') {
                st.push(ch);
            }else if(!st.isEmpty() && st.pop() == mpp.get(ch)) {
               
            }else {
                 return false;
            }

        }
        return st.isEmpty();
    }
}