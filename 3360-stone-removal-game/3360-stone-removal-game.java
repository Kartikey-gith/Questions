class Solution {
    public boolean canAliceWin(int n) {
        if(n < 10) return false;
        var win = false;
        var target = 10;
        while(n - target >= 0){
            n -= target--;
            win = !win;
        }
        return win;
    }
}