package linklist.doublylinkedlist;

public class deletekthpositionnode {
    static Node deletenode(Node head, int position){
        if (position <= 0){
            System.out.println("Position should be greater than 0");
            return head;
        }
        if (position == 1){
            head = head.next;
            if (head != null){
                head.prev = null;
            }
            return head;
        }
        Node temp = head;
        for (int i = 0; i < position-1; i++){
            if (temp == null){
                System.out.println("Position is out of bounds");
                return head;
            }
            temp = temp.next;
        }
        if (temp.next != null){
            temp.next.prev = temp.prev;
        } 
        temp.prev.next = temp.next;
    return head;
    }

    public static void main(String[] args){
        Node head = createandprintdoublylinklist.createDLL();
        head = deletenode(head, 0);
        Node temp = head;
        while (temp != null){
            System.out.print(temp.value + " -> ");
            temp = temp.next;
        }
    }
}