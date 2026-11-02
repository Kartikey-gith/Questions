class Solution {
    public int minMoves(int[] nums) {
        Arrays.sort(nums);
        int j = 0;
        for(int i = 1; i< nums.length; i++){
            j += nums[i] - nums[0];
        }
        return j;
    }
}