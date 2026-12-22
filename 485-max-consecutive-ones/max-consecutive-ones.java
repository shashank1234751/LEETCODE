class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int curr=0;
        int max=0;
        for(int num:nums){
            if(num==0){
                curr=0;
                continue;
            }
            curr++;
            if(curr>max){
                max=curr;
            }
        }
        return max;
    }
    
}