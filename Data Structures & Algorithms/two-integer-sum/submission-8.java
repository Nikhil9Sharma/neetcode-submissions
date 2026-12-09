class Solution {
    public int[] twoSum(int[] nums, int target) {
        java.util.Map<Integer, Integer> seen = new java.util.HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            int com = target - nums[i];
            if (seen.containsKey(com)) {
                return new int[]{seen.get(com), i};
            }
            seen.put(nums[i], i);
        }
        return new int[]{};
    }
}
