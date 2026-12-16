class Solution {
    public boolean isPalindrome(String s) {
        s=s.trim();
        s=s.toLowerCase();
        s=s.replaceAll("[^a-z0-9]","");
        int left=0;
        int right=s.length()-1;
        while(right>left){
            if(s.charAt(right)!=s.charAt(left)){
                return false;
            }
            left++;
            right--;
        }
        return true;
    }
}