class Solution {
    public int minimumAverageDifference(int[] nums) {
        long[] pref = new long[nums.length];
        long sum = 0;
        for(int i = 0; i < nums.length ; i++) {
            sum += nums[i];
            pref[i] = sum;
        }
        long min = Integer.MAX_VALUE;
        int ind = -1;
        int k = pref.length-1;
        for(int i = 0 ; i < pref.length ; i++){
            long avg1 = pref[i]/(i+1);
            long avg2 = (i == k) ? 0  : ( pref[k] - pref[i]) /( k -i);
            long diff = Math.abs(avg1 - avg2);
            if(diff < min) {
                min = diff;
                ind = i;
            }
        }
        return ind;
    }
}