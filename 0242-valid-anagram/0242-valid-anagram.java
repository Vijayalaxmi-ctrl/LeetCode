class Solution {
    public boolean isAnagram(String s, String t) {
        char[] sArr = s.toCharArray();
        Arrays.sort(sArr);
        String sStr = new String(sArr);
        char[] tArr = t.toCharArray();
        Arrays.sort(tArr);
        String tStr = new String(tArr);
        if(sStr.equals(tStr)) {
            return true;
        }
        return false;
    }
}