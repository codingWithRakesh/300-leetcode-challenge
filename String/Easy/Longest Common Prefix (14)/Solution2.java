
public class Solution2 {
    public String longestCommonPrefix(String[] strs) {
        if(strs.length == 1) return strs[0];
        String common = strs[0];
        for(int i = 1; i < strs.length; i++){
            int j = 0;
            for(j = 0; j < common.length() && j < strs[i].length(); j++){
                if(common.charAt(j) != strs[i].charAt(j)){
                    break;  
                }
            }
            if(j == 0){
                return "";
            }
            common = common.substring(0, j);
        }
        return common;
    }
    public static void main(String[] args) {
        String[] strs = {"flower","flow","flight"};
        Solution2 sol = new Solution2();
        System.out.println(sol.longestCommonPrefix(strs));
    }    
}
