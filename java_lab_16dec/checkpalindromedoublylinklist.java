package linklist.doublylinkedlist;

public class checkdoublylinklist {
    static boolean check(Node head){
        Node temp = head;
        int count = 1;
        while (temp.next != null){
            temp = temp.next;
            count++;
        }
        Node curr = head;
        for (int i = 0; i < count; i++){
            if (curr != temp){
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
            System.out.println("The linked list is a doubly linked list");
        }
        else {
            System.out.println("The linked list is not a doubly linked list");
        }
    }
}
