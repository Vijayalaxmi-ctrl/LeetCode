class Solution {
    public void moveZeroes(int[] nums) {
        int in = 0;
        for(int i = 0; i < nums.length ; i++) {
            if(nums[i] != 0) {
                int temp = nums[in];
                nums[in] = nums[i];
                nums[i] = temp;
                in++;
            }
        }
    }
}