class Solution {
    public boolean checkInclusion(String s1, String s2) {
        if(s1.length() > s2.length()) {
            return false;
        }
        int[] ch1 = new int[26];
        int[] ch2 = new int[26];
        for(int i = 0 ; i < s1.length() ; i++) {
            ch1[s1.charAt(i)-'a']++;
            ch2[s2.charAt(i)-'a']++;
        }

        if(Arrays.equals(ch1,ch2)) {
            return true;
        }

        int left = 0;
        for(int right = s1.length() ; right < s2.length()  ; right++) {
            ch2[s2.charAt(left)-'a']--;
            ch2[s2.charAt(right)-'a']++;
            left++;

            if(Arrays.equals(ch1,ch2)) {
            return true;
            }
            
        }
        return false;
    }
}