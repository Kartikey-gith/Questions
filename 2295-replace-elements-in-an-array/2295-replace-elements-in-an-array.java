class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        int n = nums.length;
        Map<Integer, Integer> valToIndex = new HashMap<>(n);

        // Store the initial index of each distinct number
        for (int i = 0; i < n; i++) {
            valToIndex.put(nums[i], i);
        }

        // Apply each replacement in O(1) average time
        for (int[] op : operations) {
            int oldVal = op[0];
            int newVal = op[1];

            int idx = valToIndex.get(oldVal);
            nums[idx] = newVal;

            valToIndex.remove(oldVal);
            valToIndex.put(newVal, idx);
        }

        return nums;
    }
}