class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        List<List<String>> ans= new ArrayList<>();
        boolean[] visited = new boolean[strs.length];
        for(int i = 0 ; i < strs.length ; i++) {
            
            if(visited[i]) continue;

            ArrayList<String> list = new ArrayList<>();
            list.add(strs[i]);
            visited[i] = true;

            for(int j = i + 1 ; j < strs.length ; j++) {
                if(!visited[j] && isAnagram(strs[i],strs[j])) {
                    list.add(strs[j]);
                    visited[j] = true;
                }
            }
            ans.add(list);

        }
        return ans;
    }

    public boolean isAnagram(String str1 , String str2) {
        if(str1.length() != str2.length()) {
            return false;
        }
        char[] a = str1.toCharArray();
        char[] b = str2.toCharArray();
        Arrays.sort(a);
        Arrays.sort(b);

        return Arrays.equals(a,b);
    }
}