class Solution {
    public String replaceDigits(String s) {
        char[] arr = s.toCharArray();
        for(int i = 0 ; i < arr.length ; i++) {
            if(Character.isDigit(arr[i])) {
                arr[i] = shifts(arr[i-1],arr[i]);
            }
        }
        return new String(arr);
    }
    public char shifts(char a, char b) {
        int n = b - '0';
        return (char) (a + n);
    }
}