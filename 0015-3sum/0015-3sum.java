class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();
        Arrays.sort(nums);
        for(int i = 0 ; i < nums.length ; i++) {
            if(i>0 && nums[i] == nums[i-1]) {
                continue;
            }
            int l = i+1;
            int m = nums.length - 1;
            while(l < m) {
                if(nums[i] + nums[l] + nums[m] == 0) {
                    ArrayList<Integer> temp = new ArrayList<>(Arrays.asList(nums[i],nums[l],nums[m]));
                    ans.add(temp);
                    l++;
                    m--;
                    while(l < m && nums[l] == nums[l-1]) l++;
                    while(l < m && nums[m] == nums[m+1]) m--;
                }else if(nums[i] + nums[l] + nums[m] > 0) {
                    m--;
                }else {
                    l++;
                }
            }
        }
        return ans;
    }
}