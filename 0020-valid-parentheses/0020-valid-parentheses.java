class Solution {
    public boolean isValid(String s) {
        HashMap<Character,Character> mpp = new HashMap<>();
        mpp.put('}','{');
        mpp.put(')','(');
        mpp.put(']','[');
        Stack<Character> st= new Stack<>();
        if(s.length() <= 1) {
            return false;
        }
    
    for(int i = 0 ; i < s.length() ; i++) {
        if(s.charAt(i)== '(' || s.charAt(i) == '{' || s.charAt(i)== '[')  {
            st.push(s.charAt(i));
        }else if(st.isEmpty() || mpp.get(s.charAt(i)) != st.pop()) {
                return false;
            }
            
        
    }
        return st.isEmpty();
    }
}