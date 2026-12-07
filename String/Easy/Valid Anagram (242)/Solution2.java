import java.util.Arrays;

public class Solution2 {
    public boolean isAnagram(String s, String t) {
        if(s.length() != t.length()){
            return false;
        }
        char[] sChar = s.toCharArray();
        char[] tChar = t.toCharArray();

        Arrays.sort(sChar);
        Arrays.sort(tChar);

        // int j = 0;
        for(int i = 0, j = 0; i < s.length(); i++, j++){
            if(sChar[i] != tChar[j]){
                return false;
            }
        }
        return true;
    }
    public static void main(String[] args){
        String s = "anagram";
        String t = "nagaram";
        Solution2 sol = new Solution2();
        System.out.println(sol.isAnagram(s,t));
    }
}
