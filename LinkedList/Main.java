
import java.util.*;
class node{
    int data;
    node address;
    node(int value){
        data = value;
    }
}
class linkedlist{
    node head;
    node prev;
    
        
    void add(int val){
        node x = new node(val);
        
    if(head==null){
    head=x;
    prev=x;
    }else{
    prev.address=x;
    prev=prev.address;
    }
    }
    void dis(){
        node temp=head;
        while(temp!=null){
        System.out.print(temp.data+ " ");
        temp=temp.address;
    }
    }
    
}
class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        linkedlist l = new linkedlist();
        int n=sc.nextInt();
        for(int i =0;i<n;i++){
        l.add(sc.nextInt());
    }
        l.dis();
    }
}
