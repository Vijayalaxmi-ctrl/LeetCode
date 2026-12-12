class Solution {
    public boolean isAnagram(String s, String t) {
        HashMap<Character,Integer> mpp = new HashMap<>();
        for(int i = 0 ; i < s.length() ; i++) {
            char ch = s.charAt(i);
            mpp.put(ch,mpp.getOrDefault(ch,0)+1);
        }
        for(int j = 0 ; j < t.length() ; j++) {
            char ch1 = t.charAt(j);
            if(!mpp.containsKey(ch1)) {
                return false;
            }else {
                mpp.put(ch1,mpp.get(ch1)-1);
                if(mpp.get(ch1) == 0) {
                    mpp.remove(ch1);
                }
            }
        }
        return mpp.isEmpty();
    }
}