import java.util.ArrayList;
import java.util.List;

class Solution {
    public List<Integer> sequentialDigits(int low, int high) {
        List<Integer> result = new ArrayList<>();
        String digits = "123456789";
        
        // Outer loop controls the length of the number (from 2 digits up to 9 digits)
        for (int length = 2; length <= 9; length++) {
            
            // Inner loop controls the starting index in our "123456789" string
            // We stop at 9 - length to avoid out-of-bounds errors
            for (int start = 0; start <= 9 - length; start++) {
                
                // Extract the sequential substring
                String sub = digits.substring(start, start + length);
                int num = Integer.parseInt(sub);
                
                // If it falls within the range, add it
                if (num >= low && num <= high) {
                    result.add(num);
                }
            }
        }
        
        return result;
    }
}
