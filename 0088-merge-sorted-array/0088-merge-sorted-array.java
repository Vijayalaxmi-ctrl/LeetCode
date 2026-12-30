class Solution {
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        // int i = 0;
        // int j = 0;
        // int k = m + n;
        // while(i < m && j < n) {
        //     if(nums1[i] > nums2[j]) {
        //         int temp = nums1[i];
        //         nums1[i] = nums2[j];
        //         nums2[j] = temp;
        //         j++;
        //     }else {
        //         i++;
        //     }
        //     }
        //     for(int x = i ; x < nums2.length ; x++) {
        //         nums1[x] = nums2[j++]; 
        //     }

        int[] num = new int[m + n];
        int i = 0; 
        int j = 0;
        int index = 0;
        while(i < m && j < n) {
            if(nums1[i] <= nums2[j]) {
                num[index++] = nums1[i++];
            }else {
                num[index++] = nums2[j++];
            }
        }
        while( i < m) {
            num[index++] = nums1[i++];
        }
        while( j < n) {
            num[index++] = nums2[j++];
        }
        for(int x = 0 ; x < index ; x++) {
            nums1[x] = num[x];
        }
        }
    }
