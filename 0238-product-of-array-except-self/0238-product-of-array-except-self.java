class Solution {
    public int[] productExceptSelf(int[] nums) {
        int pref = 1;
        int suff = 1;
        int[] res = new int[nums.length];
        for(int i = 0 ; i < nums.length ; i++) {
            res[i] = pref;
            pref *= nums[i];
        }
        for(int j = nums.length - 1 ; j >= 0 ; j--) {
            res[j] *= suff;
            suff *= nums[j];
        }
        return res;
    }

}