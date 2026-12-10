class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        //List<List<String>> ans = new ArrayList<>();
        HashMap<String,List<String>> mpp = new HashMap<>();
        for(int i = 0 ; i < strs.length ; i++) {
            char[] ch = strs[i].toCharArray();
            Arrays.sort(ch);
            String word = new String(ch);

            if(!mpp.containsKey(word)) {
                mpp.put(word,new ArrayList<>());
            }
            //mpp.put(word,strs[i]);
            mpp.get(word).add(strs[i]);
        }
        return new ArrayList<>(mpp.values());
    }
}