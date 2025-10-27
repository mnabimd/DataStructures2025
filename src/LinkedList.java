public class LinkedList {
    Node head; // head

    //    Methods --------------------------------------------
    //    Create a new node.
    //    Set its next pointer to the current head.
    //    Update the head to the new node.
    public void insertAtBeginning(int data) {
        Node newNode = new Node(data);

        newNode.next = head;
        head = newNode;
    }


    //    Check if the list is empty.
//Set head to head.next.
    public void deleteFromBeginning() {
        if (head == null) {
            System.out.println("No item exists");
            return;
        }
        head = head.next;
    }

    //    Create a new node.
//    If the list is empty, set head to the new node.
//            Otherwise, traverse to the last node.
//    Set the last node’s next pointer to the new node.
    public void insertAtEnd(int data) {
        Node newNode = new Node(data);

        if (head == null) {
            head = newNode;
            return;
        }

        Node current = head;

        while (current.next != null) {
            current = current.next;
        }
        current.next = newNode;
    }

    //    Check if the list is empty or has only one node.
//Traverse to the second-last node.
//Set its next pointer to null.
    public void deleteFromEnd() {
        if (head == null) {
            System.out.println("List is empty");
            return;
        }
        if (head.next == null) {
            head = null;
            return;
        }
        Node current = head;
        while (current.next.next != null) {
            current = current.next;
        }
        current.next = null;
    }

    //    Print (Traversal)
    public void traverseIterative() {
        Node current = head;

        while (current != null) {
            System.out.print(current.data + " ");
            current = current.next;
        }
        System.out.println();
    }
}
