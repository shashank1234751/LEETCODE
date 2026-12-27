class Solution {
    public int[] rearrangeArray(int[] nums) {
        int ev=0;int odd=1;
        int[] ans=new int[nums.length];
        for(int num:nums){
            if(num>0){
                ans[ev]=num;
                ev+=2;
            }
            else{
                ans[odd]=num;
                odd+=2;
        }
        }
        return ans;
    }
}