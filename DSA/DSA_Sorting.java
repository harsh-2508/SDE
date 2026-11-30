package DSA;

public class DSA_Sorting {
  static void swap(int[] nums,int i,int j){
    int temp=nums[i];
    nums[i]=nums[j];
    nums[j]=temp;
  }

  public static void divide(int[] arr ,int si,int ei){
    if(si>=ei){
      return;
    }

    int mid=si+(ei-si)/2;

    divide(arr, si, mid);
    divide(arr,mid+1,ei);
    conquer(arr,si,mid,ei);
  }

  public static void conquer(int[] arr,int si,int mid,int ei){
    int merged[]=new int[ei-si+1];
    int idx1=si;
    int idx2=mid+1;
    int x=0;

    while(idx1<=mid && idx2<=ei){
      if(arr[idx1]<=arr[idx2]){
        merged[x++]=arr[idx1++];
      }
      else{
        merged[x++]=arr[idx2++];
      }
    }
    while(idx1<=mid){
      merged[x++]=arr[idx1++];
    }

    while(idx2<=ei){
      merged[x++]=arr[idx2++];
    }

    for(int i=0,j=si;i<merged.length;i++,j++){
      arr[j]=merged[i];
    }
  }


  public static void quickSort(int[] arr,int low,int high){
    if(low<high){
      int pi=partition(arr,low,high);

      quickSort(arr, low, pi-1);
      quickSort(arr,pi+1,high);
    }
  }

  public static int partition(int[] arr,int low,int high){
    int pivot=arr[high];

    int i=low-1;

    for(int j=low;j<high;j++){
      if(arr[j]<=pivot){
        i++;
        int temp=arr[i];
        arr[i]=arr[j];
        arr[j]=temp;
      }

    }

    int temp=arr[i+1];
    arr[i+1]=arr[high];
    arr[high]=temp;

    return i+1;
  }

  public static void main(String[] args) {
    int[] arr={10,9,8,5,7,1};

    // quick sort
    quickSort(arr,0,5);

    // Merge Sort
    // divide(arr,0, 5);


    

    // insertion sort
    // for(int i=1;i<arr.length;i++){
    //   int j=i-1;
    //   int key=arr[i];

    //   while(j>=0 && key<arr[j]){
    //     arr[j+1]=arr[j];
    //     j--;
    //   }
    //   arr[j+1]=key;
    // }

    // selection sort
    // for(int i=0;i<arr.length-1;i++){
    //   int min_idx=i;

    //   for(int j=i+1;j<arr.length;j++){
    //     if(arr[j]<arr[min_idx]){
    //       min_idx=j;
    //     }
    //   }
    //   swap(arr,i,min_idx);
      
    // }




    // Bubble Sort

    // for(int i=0;i<arr.length-1;i++){
    //   boolean isSwapped=false;
    //   for(int j=0;j<arr.length-i-1;j++){
    //     if(arr[j]>arr[j+1]){
    //       int temp=arr[j];
    //       arr[j]=arr[j+1];
    //       arr[j+1]=temp;
    //       isSwapped=true;
    //     }

    //   }
    //   if(!isSwapped){
    //       break;
    //     }
    // }

    for(int num:arr){
      System.out.print(num+" ");
    }

  }
  
}
