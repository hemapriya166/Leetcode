class Solution {
    public String trafficSignal(int timer) {
        String s="Invalid";
        if(timer==0){
            s="Green";
            return s;
        }
        else if(timer==30){
            s="Orange";
            return s;
        }
        else if(30<timer&&timer<=90){
             s="Red";
             return s;
        }
        return s;
    }
}