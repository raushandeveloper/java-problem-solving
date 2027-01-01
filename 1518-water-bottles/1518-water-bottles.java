class Solution {
    public int numWaterBottles(int numBottles, int numExchange) {
        int ans = numBottles;
        while(numBottles>=numExchange){
            int newBottels = numBottles / numExchange;
            int remBottles = numBottles % numExchange;
            ans = ans + newBottels;
            numBottles = newBottels + remBottles;
        }
            return ans;
    }
} 