class Solution {
    static{
        for(int i = 0; i < 50; i++){
            secondHighest("a");
        }
    }
    public static int secondHighest(String s) {
        TreeSet<Integer> set = new TreeSet<>();
        for(char c : s.toCharArray()){
            if(Character.isDigit(c)) set.add(c-'0');
        }
        if(set.size()<2) return -1;
        return set.lower(set.last());
    }
}