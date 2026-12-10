import java.util.Scanner;

public class PalindromeReverseCheck {
    public static void main(String[] args){
    Scanner sc=new Scanner(System.in);
    String s=sc.nextLine();
    Solution sol=new Solution();
    System.out.println(sol.palindromeCheck(s));
    sc.close();
}
}
class Solution {   
    public boolean palindromeCheck(String s) {
        String rev="";
        int i=s.length()-1;
        return reversecheck(rev,s,i);
        }
        public boolean reversecheck(String rev,String s,int i){
        
        if(i<0){
            return rev.equals(s);
        
        }
        rev+=s.charAt(i--);
        return reversecheck(rev,s,i);
    }
}
