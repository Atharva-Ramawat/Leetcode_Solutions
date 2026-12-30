class Solution {
    public String kthDistinct(String[] arr, int k) {
        
        HashMap<String,Integer> table = new HashMap<>();
        
        for(int i =0;i<arr.length;i++){
            table.put(arr[i],table.getOrDefault(arr[i],0)+1);
        }
        int count =0;
        String s;
        for(int i =0;i<arr.length;i++) {
            if (table.get(arr[i])==1) {
                count++;
                if(count == k){
                    return arr[i];
                }
            }
        }
        return "";
    }
}