import java.util.*;
class Main{
    public static void main(String args[]){
        int arr[]={1,4,6,7,3};
        int n = arr.length;
        Arrays.sort(arr);
        boolean j=true;
        for(int i =0;i<n-1;i++){
            if(arr[i]>arr[i+1]){
                j=false;
            }
            
        }
        if(j==true){
            System.out.println("Array Sorted");
        }else{
            System.out.println("Array not Sorted");
        }
    }
}
