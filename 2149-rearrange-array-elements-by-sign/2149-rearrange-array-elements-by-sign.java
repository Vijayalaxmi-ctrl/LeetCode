class Solution {
    public int[] rearrangeArray(int[] nums) {
        int[] ans = new int[nums.length];
        int k = 0;
        int x=0;
        
        for(int i = 0 ; i < nums.length ; i++) {
            if(nums[i] > 0) {
                ans[2*k] = nums[i];
                k++;
            }else {
                ans[2*x+1] = nums[i];
                x++;
            }
            
        }
        return ans;
    }
}