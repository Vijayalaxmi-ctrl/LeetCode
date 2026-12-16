class Solution {
    public int evalRPN(String[] tokens) {
        Stack<Integer> st = new Stack<>();
        for(int i = 0 ; i < tokens.length ; i++) {
            if(tokens[i].equals("+") || tokens[i].equals("-") || tokens[i].equals("*") || tokens[i].equals("/")) {
                int y = st.pop();
                char operation = tokens[i].charAt(0);
                int x = st.pop();
                int res = calculate(x,y,operation);
                st.push(res);
            }else {
                st.push(Integer.parseInt(tokens[i]));
            }
        }
        return st.peek();
    }

    public int calculate(int x , int y , char op) {
        return switch(op) {
            case '+' ->  x + y;
            case '-' ->  x - y;
            case '*' ->  x * y;
            case '/' ->  x / y;
            default -> -1;
        };
    }
}