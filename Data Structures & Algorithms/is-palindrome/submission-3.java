class Solution {
    public boolean isPalindrome(String s) {
        char[] chs=s.toLowerCase().toCharArray();
        int l=0, r=chs.length-1;
        while(l<r){
            while(l<r && !Character.isLetterOrDigit(chs[l])) ++l;
            while(l<r && !Character.isLetterOrDigit(chs[r])) --r;

            if(chs[l]!=chs[r])  return false;

            ++l;
            --r;
        }
        return true;
    }
}
