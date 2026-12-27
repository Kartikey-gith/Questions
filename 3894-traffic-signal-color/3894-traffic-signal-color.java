class Solution {
    public String trafficSignal(int timer) {
        return (timer < 30 && timer != 0)?"Invalid":timer == 0?"Green":(timer==30)?"Orange":(timer <= 90)?"Red":"Invalid";
    }
}