import java.util.*;

public class Solution1 {
    public int longestPalindrome(String s) {
        if(s.length() < 2){
            return 1;
        }

        Map<Character,Integer> map = new HashMap<>();
        for(char c: s.toCharArray()){
            if(map.containsKey(c)){
                int val = map.get(c);
                map.put(c,val + 1);
            }else{
                map.put(c,1);
            }
        }

        if(map.size() == 1){
            return s.length();
        }

        int longestLength = 0;
        int getOdd = 0;
        for(char key: map.keySet()){
            if(map.get(key) % 2 == 0){
                longestLength += map.get(key);
            }else if(getOdd < 1){
                longestLength += map.get(key);
                getOdd++;
            }else if(map.get(key) > 2){
                longestLength += map.get(key) - 1;
            }
        }

        return longestLength;
    }
    public static void main(String[] args){
        String s = "abccccdd";
        Solution1 sol = new Solution1();
        System.out.println(sol.longestPalindrome(s));
    }
}
