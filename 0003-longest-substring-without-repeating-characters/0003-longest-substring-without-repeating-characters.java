import java.util.*;
class Solution {
    public int lengthOfLongestSubstring(String s) {
        int ans=0;
        ArrayList<Character> sub=new ArrayList<>();
        for(char ch : s.toCharArray()){
            while(sub.contains(ch)){
                sub.remove(0);
            }
            sub.add(ch);
            if(sub.size()>ans){
                ans=sub.size();
            }
        }
        return ans;      
    }
}