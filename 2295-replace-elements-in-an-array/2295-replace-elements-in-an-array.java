class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        HashMap<Integer,Integer> mp = new HashMap<>();
        for(int i = 0 ; i < nums.length ; i++) {
            mp.put(nums[i],i);
        }
        for(int j = 0 ; j < operations.length ; j++) {
            int ind = mp.get(operations[j][0]);
            nums[ind] = operations[j][1];
            mp.remove(operations[j][0]);
            mp.put(nums[ind],ind);
        }
        return nums;
    }
}