import java.util.Arrays;

class TransFormArray{
    public void transFormArray(int arr[]){
        
        int x=0;
        for(int i=0;i<arr.length;i++){
            int min=Integer.MAX_VALUE;
            int minindex=-1;
            
            for(int j=0;j<arr.length;j++){
                if(arr[j]<min && arr[j]>0){
                min=arr[j];
                minindex=j;
                }
            }
            arr[minindex]=x;
            x--;
        }
        for(int i=0;i<arr.length;i++){
            arr[i]=arr[i]*(-1);
        }
        System.out.println(Arrays.toString(arr));
    }
}


public class b {
    public static void main(String[] args) {
        int arr[]={54,11,28,47,91,63};
        TransFormArray obj=new TransFormArray();
        obj.transFormArray(arr);
    }
}
