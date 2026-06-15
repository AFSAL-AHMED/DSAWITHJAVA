import java.util.*;
class Main{
    public static void main(String args[]){
        int arr[]={1,4,6,7,3};
        int n = arr.length;
        int odd=0;
        int even=0;
        for(int i=0;i<n;i++){
            if(arr[i]%2!=0){
                odd++;
            
            
        }
        else{
            even++;
        }
    }
    System.out.println("odd="+odd);
    System.out.println("even="+even);
    
}
}
