import java.util.*;
class Main{
    public static void main(String args[]){
        int arr[]={1,2,3,4,5};
        int k=2;
        rightrotate(arr,k);
        System.out.println("Right Rotation by k position");
        System.out.print(Arrays.toString(arr));
    }
    public static void rightrotate(int arr[],int k){
        int n = arr.length;
        k=k%n;
        reverse(arr,0,n-1);
        reverse(arr,0,k-1);
        reverse(arr,k,n-1);
        
    }
    public static void reverse(int arr[],int start,int end){
        int temp;
        while(start<end){
            temp=arr[start];
            arr[start]=arr[end];
            arr[end]=temp;
            start++;
            end--;
        }
    }
}
