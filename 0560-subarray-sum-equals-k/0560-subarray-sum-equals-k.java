class Solution {
    public int subarraySum(int[] nums, int k) {
        HashMap<Integer,Integer> mpp = new HashMap<>();
        int cnt = 0;
        mpp.put(0,1);
        int sum = 0;
        for(int i = 0 ; i < nums.length ; i++) {
            sum += nums[i];
            int rem = sum - k;
            if(mpp.containsKey(rem)) {
                int x = mpp.get(rem);
                cnt+=x;
            }
            mpp.put(sum,mpp.getOrDefault(sum,0)+1);
           
        }
        return cnt;
    }
}