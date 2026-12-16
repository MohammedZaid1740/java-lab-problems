package linklist.doublylinkedlist;

public class checkpalindromedoublylinklist {
    static boolean check(Node head){
        Node temp = head;
        int count = 1;
        while (temp.next != null){
            temp = temp.next;
            count++;
        }
        Node curr = head;
        for (int i = 0; i < count/2; i++){
            if (curr.value != temp.value){
                return false;
            }
            curr = curr.next;
            temp = temp.prev;
        }
        return true;

    }
    public static void main(String[] args){
        Node head = createandprintdoublylinklist.createDLL();
        boolean isDoublyLinkedList = check(head);
        if (isDoublyLinkedList){
            System.out.println("The linked list is a palindrome doubly linked list");
        }
        else {
            System.out.println("The linked list is not a palindrome doubly linked list");
        }
    }
}
