import java.util.Scanner;
public class codeforces{
  public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    int testCases=sc.nextInt();
    while(testCases>0){
      testCases--;
      int n=sc.nextInt();
      char ch=sc.next().charAt(0);
      String s=sc.next();
      int count=0;
      for(int i=0;i<n/2;i++){
        char left=s.charAt(i);
        char right=s.charAt(n-i-1);
        if(left!=right){
          if(left==ch ||right==ch){
          count++;
          }
          else{
          count=count+2;
        }
        }
        System.out.println(count);
      }
    }
  }
}