import java.util.*;
class Main{
    public static void main(String args[]){
        int arr[] = {1,2,3,4,5};
        System.out.println("right rotation");
        int l = arr.length;
        int t=arr[l-1];
        for(int i=l-1;i>0;i--){
            arr[i]=arr[i-1];
        }
        arr[0]=t;
        System.out.println(Arrays.toString(arr));
        
    }
}
