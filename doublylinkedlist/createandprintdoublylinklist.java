package linklist.doublylinkedlist;
import java.util.Scanner;

public class createandprintdoublylinklist {
   static Node createDLL(){
    Node head = null;
    Node prev = null;
    for (int i = 1; i <= 5; i++){
    Node newNode = new Node();
    newNode.value = i*10;
    newNode.next = null;
    newNode.prev = null;
    if (head == null){
        head = newNode;
    }
    if (prev != null){
        prev.next = newNode;
        newNode.prev = prev;
    }
        
        prev = newNode;
    }
    return head;
   }

   public static void main(String[] args){
   Node head = createDLL();
   
     Node temp = head;
   while (head != null){
    System.out.print(head.value + " ");
    head = head.next;
   }
   
    
   System.out.println();
        
        while (temp.next != null) {
            temp = temp.next;
        }

        while (temp != null) {
            System.out.print(temp.value + " ");
            temp = temp.prev;
        }
    }
}


