class Solution {
    public int maximumProduct(int[] nums) {
        Arrays.sort(nums);
        int prod = 1;
        int prodN = 0;
        int k = 3;
        while(k > 0) {
            prod *= nums[nums.length-k];
            k--;
        }
        prodN = nums[0] * nums[1] * nums[nums.length-1];
        return Math.max(prod,prodN);
    }
}