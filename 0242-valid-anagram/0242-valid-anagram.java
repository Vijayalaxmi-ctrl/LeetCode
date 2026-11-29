class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length() != t.length()) {
            return false;
        }
        HashMap<Character,Integer> mp = new HashMap<>();
        for(int i = 0 ; i < s.length() ; i++) {
            mp.put(s.charAt(i),mp.getOrDefault(s.charAt(i),0)+1);
        }

        for(int j = 0; j < t.length() ; j++) {
            if(!mp.containsKey(t.charAt(j)) || mp.get(t.charAt(j)) == 0) {
                return false;
            }
            mp.put(t.charAt(j),mp.get(t.charAt(j))-1);
        }
        return true;
    }
}