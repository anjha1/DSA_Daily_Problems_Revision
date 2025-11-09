import java.util.Arrays;

class Solution{
    public void indexArray(int arr[]){
        int Arr[]=new int[arr.length];
        for(int i=0;i<arr.length;i++){
            Arr[i]=arr[i];
        }
        Arrays.sort(Arr);

        for(int i=0;i<arr.length;i++){
            for(int j=0;j<arr.length;j++){
                if(Arr[i]==arr[j]){
                    arr[j]=i;
                }
            }
        }
        System.out.println(Arrays.toString(arr));

        
    }
}




public class a{
    public static void main(String[] args) {
        int arr[]={54,11,28,47,91,63};
        Solution obj=new Solution();
        obj.indexArray(arr);
    }
}