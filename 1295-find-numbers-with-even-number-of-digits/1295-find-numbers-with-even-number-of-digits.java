class Solution {
    public int findNumbers(int[] nums) {
        int evenNum = 0;
        for(int i = 0 ; i < nums.length ; i++) {
            int n = nums[i];
            int cnt  = 0;
            while(n > 0) {
                int rem = n % 10;
                cnt++;
                n = n/10;
            }
            if(cnt % 2 == 0) {
                evenNum++;
            }
        }
        return evenNum;
    }
}