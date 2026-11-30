package leetcode150;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;;

public class SlidingWindow {

  public static List<Integer> firstNegative(int[] arr,int k){

    List<Integer> result=new ArrayList<>();
    Queue<Integer> queue=new LinkedList<>();
    int i=0; //start of window
    int j=0; // end of window

    while(j<arr.length){
      // if negative add in queue
      if(arr[j]<0){
        queue.offer(arr[j]);
      }
      // if j not reached window size increase j
      if(j-i+1<k){
        j++;
      }
      //. if window size reached by j , add element in result either 0 or negative element ,and shift the window ie increase i
      else if(j-i+1==k){
        if(queue.isEmpty()){
          result.add(0);
        }
        else{
          result.add(queue.peek());
        }
        // shift window ,remove first element of window and i++
        if(!queue.isEmpty() && arr[i]==queue.peek()){
          queue.poll();
        }
        i++;
        j++;
      }
    }

    return result;
  }

  public static void main(String[] args) {

    int[] arr={-8,2,4,-1,5,6,-1};
    int k=2;
    System.out.println(firstNegative(arr, k));
    
  }
  
}
