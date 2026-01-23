class Solution {
    public int minimumPairRemoval(int[] nums) {
        List<Long> list = new ArrayList<>();
        for (int num : nums) {
            list.add((long)num);
        }

        int operations = 0;

        while (!is_sorted(list)) {
            Long minSum = Long.MAX_VALUE;
            int index = -1;

            for (int i = 0; i < list.size() - 1; i++) {
                Long sum = list.get(i) + list.get(i + 1);
                if (sum < minSum) {
                    minSum = sum;
                    index = i;
                }
            }

            if (index != -1) {
                list.set(index, minSum);  
                list.remove(index + 1); 
                operations++;
            }
        }
        return operations;
    }
    public static boolean is_sorted(List<Long> list) {
        for (int i = 0; i < list.size() - 1; i++) {
            if (list.get(i) > list.get(i + 1)) {
                return false;
            }
        }
        return true;
    }
}
