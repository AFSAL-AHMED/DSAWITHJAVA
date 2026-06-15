import java.util.*;
class Main{
    public static void main(String args[]){
        int arr[]={1,2,3,4,5};
        System.out.println("Prefix Sum Array");
        int n=arr.length;
        int arr2[]=new int[n];
        arr2[0]=arr[0];
        for(int i=1;i<n;i++){
            arr2[i]=arr2[i-1]+arr[i];
        }
        for(int i=0;i<n;i++){
            System.out.println(arr2[i]);
            
        }
    }
}
