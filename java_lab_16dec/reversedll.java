package linklist.doublylinkedlist;

public class reversedll {
    static Node reverse(Node head){
        if (head == null || head.next == null){
            return head;
        }
        Node curr = head;
        Node prev = null;
        Node next = null;
        while (curr != null){
            next = curr.next;
            curr.next = prev;
            curr.prev = next;
            prev = curr;
            curr = next;
        }
        head = prev;
        return head;
    }
    public static void main(String[] args){
        Node head = createandprintdoublylinklist.createDLL();
        head = reverse(head);
        Node temp = head;
        while (head != null){
            System.out.print(head.value + " ");
            head = head.next;
        }
    }
}
