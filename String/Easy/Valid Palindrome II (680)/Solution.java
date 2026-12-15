
public class Solution {
    public boolean validPalindrome(String s) {
        int i = 0;
        int j = s.length() - 1;

        while(i < j){
            if(s.charAt(i) != s.charAt(j)){
                return isCheck(s,i+1,j) || isCheck(s,i,j-1);
            }
            i++;
            j--;
        }
        return true;
    }
    private boolean isCheck(String s, int i, int j){
        while(i < j){
            if(s.charAt(i) != s.charAt(j)){
                return false;
            }
            i++;
            j--;
        }
        return true;
    }
    public static void main(String[] args){
        String s = "abca";
        Solution sol = new Solution();
        System.out.println(sol.validPalindrome(s));
    }    
}
