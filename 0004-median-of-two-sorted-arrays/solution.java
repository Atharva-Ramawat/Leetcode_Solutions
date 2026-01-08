class Solution {
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        int len1 = nums1.length;
        int len2 = nums2.length;
        int[] merged = new int[len1 + len2];
        
        int i =0 ;
        int j= 0;
        int k =0;
        
        while(i < len1 && j < len2){
            if(nums1[i] < nums2[j]){
                merged[k] = nums1[i];
                i++;
                
            }
            else{
                merged[k] = nums2[j];
                j++;
                
            }
            k++;                
    }

        while (i < len1) {
        merged[k] =nums1[i] ;
        i++;
        k++;
    }

        while (j < len2) {
        merged[k] =nums2[j] ;
        j++;
        k++;
    }
        
        if (merged.length % 2 == 1) {
            int res = merged.length/2 ;
            return (double) merged[res];
        }
        else  {
            int mid1 = merged[(merged.length/2)-1] ;
            int mid2 = merged[merged.length/2];

            return (mid1 + mid2)/2.0;
        }
    }
}
