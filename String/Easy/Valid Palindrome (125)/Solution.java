
public class Solution {
    public boolean isPalindrome(String s) {
        if(s.length() == 0) return true;

        StringBuilder str = new StringBuilder();
        for(char c: s.toLowerCase().toCharArray()){
            if((c >= 'a' && c <= 'z') || (c >= '0' && c <= '9')){
                str.append(c);
            }
        }

        s = str.toString();
        int i = 0;
        int j = s.length() - 1;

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
        String s = "A man, a plan, a canal: Panama";
        Solution sol = new Solution();
        System.out.println(sol.isPalindrome(s));
    }
}
