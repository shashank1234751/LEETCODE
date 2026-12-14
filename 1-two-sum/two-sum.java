import java.util.HashMap;
class Solution {
    public int[] twoSum(int[] nums, int target) {
    HashMap<Integer,Integer> map=new HashMap<>();
    int aim;
    for(int i=0;i<nums.length;i++){
        aim=target-nums[i];
        if(map.containsKey(aim)){
            return new int[]{i,map.get(aim)};
        }else{
            map.put(nums[i],i);
        }
    }
    return new int[]{};
    }
}