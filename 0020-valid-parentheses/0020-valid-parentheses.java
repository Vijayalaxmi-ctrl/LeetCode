class Solution {
    public boolean isValid(String s) {
        HashMap<Character,Character> mp = new HashMap<>();
        mp.put('}','{');
        mp.put(']','[');
        mp.put(')','(');
        Stack<Character> st = new Stack<>();

        for(int i = 0; i < s.length() ; i++) {
            if(s.charAt(i) == '(' || s.charAt(i) == '{' || s.charAt(i) == '[') {
                st.push(s.charAt(i));
            }else if(st.isEmpty() || st.pop() != mp.get(s.charAt(i))){
                return false;
            }
        }
        return st.isEmpty();
    }
}