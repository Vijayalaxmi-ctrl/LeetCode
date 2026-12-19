class Solution {
    public int longestConsecutive(int[] nums) {
        int max =0;
        HashSet<Integer> mpp = new HashSet<>();
        for(int i = 0 ; i < nums.length ; i++) {
            mpp.add(nums[i]);
        }

        for(int num: mpp) {
            if(!mpp.contains(num-1)) {
                int ele = num;
                int cnt =1;
            
            while(mpp.contains(ele+1)) {
                cnt++;
                ele++;
            }
            max = Math.max(max,cnt);
            mpp.add(ele);
            }
        }
        return max;
    }
}