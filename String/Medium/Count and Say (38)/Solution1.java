
public class Solution1 {
    public String countAndSay(int n) {
        StringBuilder st = new StringBuilder();
        if(n == 1) return "1";
        String lS = countAndSay(n - 1);
        char c = lS.charAt(0);
        int count = 1;
        for(int i = 1; i < lS.length(); i++){
            if(c == lS.charAt(i)){
                count++;
            }else{
                st.append(count).append(c);
                count = 1;
                c = lS.charAt(i);
            }
        }
        st.append(count).append(c);
        
        return st.toString();
    }
    public static void main(String[] args) {
        Solution1 sol = new Solution1();
        System.out.println(sol.countAndSay(5));
    }
}
