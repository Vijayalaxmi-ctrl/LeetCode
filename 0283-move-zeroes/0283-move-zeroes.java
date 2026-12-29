class Solution {
    public void moveZeroes(int[] nums) {

        int z = -1;
        for(int i = 0 ; i <  nums.length ; i++) {
            if(nums[i] == 0) {
                z = i;
                break;
            }
        }
        if(z < 0) {
            return;
        }
        for(int j = z+1 ; j < nums.length ; j++) {
            if(nums[j] != 0) {
                int temp = nums[j];
                nums[j] = nums[z];
                nums[z] = temp;
                z++;
            }
        }

    }
}