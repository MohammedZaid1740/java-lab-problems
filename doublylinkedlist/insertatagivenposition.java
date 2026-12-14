package linklist.doublylinkedlist;

public class insertatagivenposition {
    static Node insertAtPosition(Node head, int value, int position){
        Node newNode = new Node();
        newNode.value = value;
        newNode.next = null;
        newNode.prev = null;
        Node temp = head;
        for (int i = 0; i < position-1; i++){
            if (temp == null){
                System.out.println("Position is out of bounds");
                return head;
            }
            temp = temp.next;
        }
        newNode.next = temp;
        newNode.prev = temp.prev;
        temp.prev.next = newNode;
        temp.prev = newNode;
        return head;
    }

    public static void main(String[] args){
        Node head = createandprintdoublylinklist.createDLL();
        head = insertAtPosition(head, 25, 2);
        Node temp = head;
        while (head != null){
            System.out.print(head.value + " ");
            head = head.next;
        }
    }
}