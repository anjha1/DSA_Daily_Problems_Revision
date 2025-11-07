import java.util.Arrays;

class Solution{

    public int findMin(int arr[],int k){
        int min=Integer.MAX_VALUE;
        int inx=-1;
        for(int i=k;i<arr.length;i++){
            if(min>arr[i]){
                min=arr[i];
                inx=i;
            }
        }
        return inx;
    }
    public int[] sort(int arr[]){
        for(int i=0;i<arr.length;i++){
            int minindx=findMin(arr,i);
            int temp=arr[i];
            arr[i]=arr[minindx];
            arr[minindx]=temp;
        }
        return arr;

    }
}


public class SelectionSort {

    public static void main(String[] args) {
        int arr[]={5,8,6,4,3,2,1};
        int arr1[]={1,2,3,4,5,6,7,8};
        Solution obj=new Solution();
        int sortArray[]=obj.sort(arr);
        System.out.println(Arrays.toString(sortArray));
    }
}