import java.util.*;
class Main{
    public static void main(String args[]){
        int arr[]={1,2,3,4,5};
        System.out.println("REVERSING AN ARRAY USING TWO POINTER TECHNIQUE");
        int l =arr.length;
        int left=0;
        int right= l-1;
        int temp=0;
        while(left<right){
            temp=arr[left];
            arr[left]=arr[right];
            arr[right]=temp;
            left++;
            right--;
        }
        System.out.println(Arrays.toString(arr));
    }
}
