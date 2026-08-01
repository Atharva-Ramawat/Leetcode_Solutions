class Solution {
    public int[] intersect(int[] nums1, int[] nums2) {
        ArrayList<Integer> ar = new ArrayList<>();
        boolean[] visited = new boolean[nums2.length]; // Track matched elements in nums2
        
        for(int i = 0; i < nums1.length; i++){
            for(int j = 0; j < nums2.length; j++){
                if(!visited[j] && nums1[i] == nums2[j]){
                    ar.add(nums1[i]);
                    visited[j] = true; // Mark this element as used so it isn't matched again
                    break;
                }
            }
        }
        
        int[] array = ar.stream().mapToInt(Integer::intValue).toArray();
        return array;
    }
}
