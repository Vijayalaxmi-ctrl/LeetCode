class Solution {
    public int[] twoSum(int[] nums, int target) {
        HashMap<Integer,Integer> st = new HashMap<>();
        for(int i = 0; i < nums.length ; i++) {
            int sum = target - nums[i];
            if(st.containsKey(sum)) {
                return new int[] {i,st.get(sum)};
            }else {
                st.put(nums[i],i);
            }
        }
        return new int[] {-1,-1};
    }
}