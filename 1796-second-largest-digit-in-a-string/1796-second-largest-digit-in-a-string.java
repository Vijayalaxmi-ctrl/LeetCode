class Solution {
    public int secondHighest(String s) {
        ArrayList<Integer> list = new ArrayList<>();
        for(int i = 0 ; i < s.length() ; i++) {
            if(Character.isDigit(s.charAt(i))) {
                list.add(s.charAt(i) -'0');
            }
        }
        int largest = Integer.MIN_VALUE;
        int seclarg = -1;
        for(int i = 0 ;i < list.size() ; i++) {
            if(list.get(i) > largest) {
                if(largest != Integer.MIN_VALUE) {
                seclarg = largest;
                }
                largest = list.get(i);
            }
            if(list.get(i) > seclarg && list.get(i) < largest) {
                seclarg = list.get(i);
            }
        }
        return seclarg;
    }
}