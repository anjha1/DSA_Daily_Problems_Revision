import java.util.Arrays;

class Solution{
    public int[] sort(int arr[]){
        
        for(int i=0;i<arr.length;i++){
            Boolean swap=false;
            for(int j=0;j<arr.length-i-1;j++){
                if(arr[j]>arr[j+1]){
                    int temp=arr[j];
                    arr[j]=arr[j+1];
                    arr[j+1]=temp;
                    swap=true;
                    
                }
            }
            if(swap==false){
                break;
            }
        }
        return arr;
    }
}


public class BubbleSort{
    public static void main(String[] args) {
        int arr[]={5,8,6,4,3,2,1};
        int arr1[]={1,2,3,4,5,6,7,8};
        Solution obj=new Solution();
        int sortArray[]=obj.sort(arr1);
        System.out.println(Arrays.toString(sortArray));
    }
}