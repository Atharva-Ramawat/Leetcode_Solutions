class Solution {
    public int[] intersection(int[] nums1, int[] nums2) {
        // Step 1: Sort both arrays - O(N log N)
        Arrays.sort(nums1);
        Arrays.sort(nums2);
        
        int i = 0; 
        int j = 0; 
        
        int[] tempResult = new int[Math.min(nums1.length, nums2.length)];
        int k = 0; 
        
        while (i < nums1.length && j < nums2.length) {
            if (nums1[i] < nums2[j]) {
                i++; 
            } else if (nums1[i] > nums2[j]) {
                j++; 
            } else {
                if (k == 0 || tempResult[k - 1] != nums1[i]) {
                    tempResult[k] = nums1[i];
                    k++;
                }
                i++;
                j++;
            }
        }
        
        return Arrays.copyOf(tempResult, k);
    }
}
