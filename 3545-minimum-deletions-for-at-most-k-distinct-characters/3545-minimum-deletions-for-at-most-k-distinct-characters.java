class Solution {
    public int minDeletion(String s, int k) {
        int[] arr = new int[26];
        Set<Character> set = new HashSet<>();
        for (char c : s.toCharArray()) {
            arr[c - 'a']++;
            set.add(c);
        }
        Arrays.sort(arr);
        int min = 0, d = set.size() - k;
        for (int freq : arr) {
            if (d <= 0)
                break;
            if (freq > 0) {
                min += freq;
                d--;
            }
        }
        return min;
    }
}