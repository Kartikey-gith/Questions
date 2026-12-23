class Solution {
    public long appealSum(String s) {
        long totalAppeal = 0;
    long currentAppeal = 0;
    int[] lastPos = new int[26];
    Arrays.fill(lastPos, -1);

    for (int i = 0; i < s.length(); i++) {
        int c = s.charAt(i) - 'a';
        // Add the contribution of s[i] to all substrings ending at i
        // where s[i] has not appeared before
        currentAppeal += i - lastPos[c];
        lastPos[c] = i;
        totalAppeal += currentAppeal;
    }

    return totalAppeal;
    }
}