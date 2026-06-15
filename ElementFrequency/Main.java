import java.util.*;
class Main{
    public static void main(String args[]){
        int arr[]={1,4,6,2,7,2,2,3};
        int n = arr.length;
        System.out.println("Finding frequency of target element");
        int k=2;
        int c=0;

        for(int i=0;i<n;i++){
            if(arr[i]==k){
                c++;
            }
            
    }
    System.out.println("target="+c);
    
}
}
