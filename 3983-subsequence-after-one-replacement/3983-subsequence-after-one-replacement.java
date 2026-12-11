class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length();
        int m = t.length();
        
        if (n > m) {
            return false;
        }
        
        // pref[i] = earliest index in t that matches s[i] when matching s[0..i]
        int[] pref = new int[n];
        int j = 0;
        for (int i = 0; i < n; i++) {
            while (j < m && t.charAt(j) != s.charAt(i)) {
                j++;
            }
            if (j < m) {
                pref[i] = j;
                j++;
            } else {
                pref[i] = -1;
            }
        }
        
        // Already a valid subsequence with 0 replacements
        if (pref[n - 1] != -1) {
            return true;
        }
        
        // suff[i] = latest index in t that matches s[i] when matching s[i..n-1]
        int[] suff = new int[n];
        j = m - 1;
        for (int i = n - 1; i >= 0; i--) {
            while (j >= 0 && t.charAt(j) != s.charAt(i)) {
                j--;
            }
            if (j >= 0) {
                suff[i] = j;
                j--;
            } else {
                suff[i] = -1;
            }
        }
        
        // Try replacing s[i] for every index i
        for (int i = 0; i < n; i++) {
            int leftBound = (i == 0) ? -1 : pref[i - 1];
            int rightBound = (i == n - 1) ? m : suff[i + 1];
            
            // Ensure prefix and suffix both matched validly
            if ((i > 0 && leftBound == -1) || (i < n - 1 && rightBound == -1)) {
                continue;
            }
            
            // Check if at least 1 character exists in t between leftBound and rightBound
            if (rightBound - leftBound > 1) {
                return true;
            }
        }
        
        return false;
    }
}