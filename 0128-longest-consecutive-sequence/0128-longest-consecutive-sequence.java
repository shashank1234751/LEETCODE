import java.util.*;

class Solution {
    public int longestConsecutive(int[] nums) {

        HashSet<Integer> set = new HashSet<>();

        int longest = 0;

        for(int num : nums){
            set.add(num);
        }

        for(int n : set){

            if(!set.contains(n-1)){

                int length = 1;
                int curr = n;

                while(set.contains(curr+1)){
                    length++;
                    curr++;
                }

                longest = Math.max(length, longest);
            }
        }

        return longest;
    }
}