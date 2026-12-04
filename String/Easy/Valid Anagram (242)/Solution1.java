
public class Solution1 {
    public boolean isAnagram(String s, String t) {
        int[] arr = new int[26];
        if(s.length() != t.length()) return false;

        for(int i = 0; i < s.length(); i++){
            arr[s.charAt(i) - 'a']++;
            arr[t.charAt(i) - 'a']--;
        }

        for(int i = 0; i < 26; i++){
            if(arr[i] != 0){
                return false;
            }
        }

        return true;
    }
    public static void main(String[] args){
        String s = "anagram";
        String t = "nagaram";
        Solution1 sol = new Solution1();
        System.out.println(sol.isAnagram(s,t));
    }
}
