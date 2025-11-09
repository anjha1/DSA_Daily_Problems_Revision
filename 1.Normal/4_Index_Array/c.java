import java.util.Arrays;

class solution1 {
    public int Findmin(int arr[], int k) {
        int min = Integer.MAX_VALUE;
        int minindx = -1;
        for (int i = 0; i < arr.length; i++) {  
            if (arr[i] > k && arr[i] < min) {   
                min = arr[i];
                minindx = i;
            }
        }
        return minindx;
    }

    public void indexArray(int arr[]) {
        int p = 0;
        int k = Findmin(arr, -1);
        arr[k] = p;
        for (int i = 1; i < arr.length; i++) {
            k = Findmin(arr, p);
            p++;
            arr[k] = p;
        }
        System.out.println(Arrays.toString(arr));
    }
}

public class c {
    public static void main(String[] args) {
        int arr[] = {54, 0, 28, 47,1, 63};
        solution1 obj = new solution1();
        obj.indexArray(arr);
    }
}
