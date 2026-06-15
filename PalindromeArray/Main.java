import java.util.*;
class Main{
    public static void main(String args[]){
        int arr[]={1,2,3,2,1};
        System.out.println("Palindrome of an  ARRAY USING TWO POINTER TECHNIQUE");
        int l =arr.length;
        int left=0;
        int right= l-1;
        boolean pal=true;
        while(left<right){
            
            if(arr[left]!=arr[right]){
                pal=false;
                break;
            }
            
            left++;
            right--;
        }
        System.out.println(pal);
    }
}
