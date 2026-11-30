// class Solution {
//     public List<List<String>> groupAnagrams(String[] strs) {
//         List<List<String>> ans = new ArrayList<>();
//         for(int i = 0 ; i < strs.length ; i++) {
//             for(int j = i+1 ; j < strs.length ; j++) {
//                 List<String> st = new ArrayList<>();
//                 if(isAnagram(strs[i],strs[j])) {
//                     if(st.!contains)
//                     st.add(strs[i]);
//                     st.add(strs[j]);
//                 }
//                 ans.add(st);
//             }
//         }   
//         return ans;
//     }

//     public boolean isAnagram(String s, String t) {
//         if(s.length() != t.length()) {
//             return false;
//         }
//         HashMap<Character,Integer> mp = new HashMap<>();
//         for(int i = 0 ; i < s.length() ; i++) {
//             mp.put(s.charAt(i),mp.getOrDefault(s.charAt(i),0)+1);
//         }

//         for(int j = 0; j < t.length() ; j++) {
//             if(!mp.containsKey(t.charAt(j)) || mp.get(t.charAt(j)) == 0) {
//                 return false;
//             }
//             mp.put(t.charAt(j),mp.get(t.charAt(j))-1);
//         }
//         return true;
// }
// }

class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String,List<String>> mp = new HashMap<>();
        for(int i = 0; i < strs.length ; i++) {
            char[] arr = strs[i].toCharArray();
            Arrays.sort(arr);
            String word = new String(arr);
            
            if(!mp.containsKey(word)) {
                mp.put(word,new ArrayList<>());
            }
              mp.get(word).add(strs[i]);
            

        }
        return new ArrayList<>(mp.values());
    }

}