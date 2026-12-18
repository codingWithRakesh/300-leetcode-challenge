import java.util.Arrays;

public class Solution1 {
    public boolean closeStrings(String word1, String word2) {
        if(word1.length() != word2.length()){
            return false;
        }
        int[] word1F = new int[26];
        int[] word2F = new int[26];

        for(int i = 0; i < word1.length(); i++){
            word1F[word1.charAt(i) - 'a']++;
            word2F[word2.charAt(i) - 'a']++;
        }

        for(int i = 0; i < 26; i++){
            if((word1F[i] != 0 && word2F[i] == 0) || (word1F[i] == 0 && word2F[i] != 0)){
                return false;
            }
        }

        Arrays.sort(word1F);
        Arrays.sort(word2F);

        return Arrays.equals(word1F,word2F);
    }
    public static void main(String[] args) {
        Solution1 sol = new Solution1();
        System.out.println(sol.closeStrings("abc", "bca"));
    }
}
