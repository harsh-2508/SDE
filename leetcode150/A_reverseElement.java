package leetcode150;
public class A_reverseElement {
  public static void main(String[] args) {
    int[] arr={0,1,2,2,3,0,4,2};
    int val=2;
    
    int validElement_Index=0;
    for(int currEle:arr){
      if(currEle!=val){
        arr[validElement_Index]=currEle;
        validElement_Index++;
      }
    }
   
    for(int i=0;i<validElement_Index;i++){
      System.out.print(arr[i]+" ");
    }
  }
}
