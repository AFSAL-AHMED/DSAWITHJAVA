import java.util.*;
class Main{
    public static void main(String args[]){
        int arr[]={1,2,3,4,5};
        System.out.println("range Sum Array");
        int n=arr.length;
        int l=1;
        int r=4;
        int arr2[]=new int[n];
        arr2[0]=arr[0];
        for(int i=1;i<n;i++){
            arr2[i]=arr2[i-1]+arr[i];
        }
        int sum;
        sum=arr2[r]-arr2[l-1];
        System.out.println(sum);
    }
    
}
