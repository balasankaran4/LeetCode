class Solution {
    public String trafficSignal(int timer) {
        String result = "Invalid";
        if(timer==0){
            return result="Green";
        }
        if(timer==30){
            return result="Orange";
        }
        if(timer>30 && timer<= 90){
            return result="Red";
        }
        return result;
    }
}