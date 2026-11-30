package leetcode150;

public class A_ValidPalindrome {
  public static void main(String[] args) {
    String s="A man, a plan, a canal: Panama";
    StringBuilder str=new StringBuilder();
        for(char ch:s.toLowerCase().toCharArray()){
            if(Character.isLetterOrDigit(ch)){
                str.append(ch);
            }
        }
        String cleaned=str.toString();
        String reverse=str.reverse().toString();
        System.out.println(cleaned);
        System.out.println(reverse);
        System.out.println(cleaned.equals(reverse));

  }
  
}
