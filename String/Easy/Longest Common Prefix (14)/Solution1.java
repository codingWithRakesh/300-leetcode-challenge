
public class Solution1 {
    public static String longestCommonPrefix(String[] strs) {
        if(strs.length == 1) return strs[0];
        String common = strs[0];
        for(int i = 1; i < strs.length; i++){
            String st = "";
            for(int j = 0; j < common.length() && j < strs[i].length(); j++){
                if(common.charAt(j) == strs[i].charAt(j)){
                    st += common.charAt(j);
                }else{
                    break;
                }
            }
            common = st;
        }
        return common;
    }

    public static void main(String[] args) {
        String[] strs = {"flower","flow","flight"};
        System.out.println(longestCommonPrefix(strs));
    }
}
