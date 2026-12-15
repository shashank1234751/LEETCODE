class Solution {
    public int maxProfit(int[] prices) {
        int min=Integer.MAX_VALUE;
        int curr;
        int ans=0;
        for(int num : prices){
            if(num<min){
                min=num;
                continue;
            }
            curr=num-min;
            if(curr>ans){
                ans=curr;
            }
        }
        return ans;
    }
}