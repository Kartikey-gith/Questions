class Solution {
    public int countGoodSubstrings(String s) {
        int i = 0, j = 2, count = 0;
        while(j<s.length()){
            if(isGoodSubstring(s.substring(i,j+1))) count++;
            i++;
            j++;
        }
        return count;
    }
    public boolean isGoodSubstring(String s){
        for(char a : s.toCharArray()){
            if(s.indexOf(a) != s.lastIndexOf(a)) return false;
        }
        return true;
    }
}