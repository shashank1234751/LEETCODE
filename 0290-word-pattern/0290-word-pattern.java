import java.util.*;
class Solution {
    public boolean wordPattern(String pattern, String s) {
        HashMap<Character,String> map=new HashMap<>();
        HashSet<String> set = new HashSet<>();

        String[] str=s.split(" ");
        if(pattern.length()!=str.length){
            return false;
        }
        for(int i=0;i<pattern.length();i++){
            if(map.containsKey(pattern.charAt(i))){
                if(!str[i].equals(map.get(pattern.charAt(i)))){
                    return false;
                }
            }else{
                if(set.contains(str[i])) {
                    return false;
                }
                map.put(pattern.charAt(i),str[i]);
                set.add(str[i]);
            }
        
        }
        return true;
    }
}