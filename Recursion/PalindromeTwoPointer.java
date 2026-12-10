import java.util.*;
class PalindromTwoPointer{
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
        int left=0;
        int right=s.length()-1;
        return check(s,left,right);
    }
    public boolean check(String s,int left,int right){
        if(left>=right) return true;
        if(s.charAt(left)!=s.charAt(right)) return false;
        return check(s,left+1,right-1);
    }
}