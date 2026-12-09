class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        for(int i = 0 ; i <= s.length() - sub.length() ; i++) {
            boolean match = true;
            for(int j = 0 ; j < sub.length() ; j++) {
                char a = s.charAt(i+j);
                char b = sub.charAt(j);
                if(a == b) {
                    continue;
                }

                boolean found = false;

                for(int k = 0 ; k < mappings.length ; k++) {
                    if(mappings[k][0] == b && mappings[k][1] == a) {
                        found = true;
                        break;
                    }
                }
                if(!found) {
                    match = false;
                    break;
                }
            }
            if(match) return true;
        }
        return false;
    }
}