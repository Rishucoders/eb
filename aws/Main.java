public class Main {
    class Solution {
        public int[] twoSum(int[] numbers, int target) {
            int left = 0, right = numbers.length - 1;
            
            while (left < right) {
                int sum = numbers[left] + numbers[right];
                
                if (sum == target) {
                    // return 1-based indices as per problem requirement
                    return new int[]{left + 1, right + 1};
                } else if (sum < target) {
                    left++;
                } else {
                    right--;
                }
            }
            
            return new int[]{}; // return empty if no solution
        }
    
        // Simple test
        public static void main(String[] args) {
            Solution sol = new Solution();
            int[] numbers = {1,2,7, 9 11,};
            int target = 9;
    
            int[] result = sol.twoSum(numbers, target);
            System.out.println("[" + result[0] + ", " + result[1] + "]");
        }
    }
    
}
