package linklist.doublylinkedlist;

public class addatendandbeginningindll {
    static Node addAtEnd(Node head, int value){
        Node newNode = new Node();
        newNode.value = value;
        newNode.next = null;
        newNode.prev = null;

        if (head == null){
            head = newNode;
            return head;
        }

        Node temp = head;
        while (temp.next != null){
            temp = temp.next;
        }
        temp.next = newNode;
        newNode.prev = temp;

        return head;
    }

    static Node addAtBeginning(Node head, int value){
        Node newNode = new Node();
        newNode.value = value;
        newNode.next = null;
        newNode.prev = null;

        if (head == null){
            head = newNode;
            return head;
        }

        newNode.next = head;
        head.prev = newNode;
        head = newNode;

        return head;
    }
    public static void main(String[] args){
        Node head = createandprintdoublylinklist.createDLL();
        head = addAtEnd(head, 60);
        head = addAtBeginning(head, 0);

        Node temp = head;
        while (head != null){
            System.out.print(head.value + " ");
            head = head.next;
        }
    }
}
