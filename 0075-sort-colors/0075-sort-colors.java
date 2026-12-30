class Solution {
    public void sortColors(int[] nums) {
        int i = 0;
        int j = nums.length - 1;
        int k =0;
        while(j >= k) {
            if(nums[k] == 2) {
                swap(nums,k,j);
                j--;
            }else if(nums[k] == 1) {
                k++;
            }else {
                swap(nums,k,i);
                i++;
                k++;
            }
        }
    }
    public void swap(int[] arr, int i , int j) {
      
            int temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
            
        }
    }
