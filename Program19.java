class Program19 {

    // Node class for Circular Linked List
    class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    Node head = null;

    // Insert at end in Circular Linked List
    void insert(int data) {
        Node newNode = new Node(data);

        if (head == null) {
            head = newNode;
            newNode.next = head;   // Circular link
            return;
        }

        Node temp = head;
        while (temp.next != head) {
            temp = temp.next;
        }

        temp.next = newNode;
        newNode.next = head;  // Complete the circle
    }

    // Display all nodes of Circular Linked List
    void display() {
        if (head == null) {
            System.out.println("List is empty!");
            return;
        }

        System.out.println("Circular Linked List elements:");
        Node temp = head;

        do {
            System.out.print(temp.data + " ");
            temp = temp.next;
        } while (temp != head);

        System.out.println();
    }

    // Main method
    public static void main(String[] args) {
        Program19 cll = new Program19();

        cll.insert(5);
        cll.insert(15);
        cll.insert(25);
        cll.insert(35);

        cll.display();
    }
}
