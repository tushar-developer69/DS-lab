import java.util.Scanner;

class Program17 {

    // Node class
    class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    Node head = null;
    Scanner sc = new Scanner(System.in);

    // Insert at Start
    void insertAtStart() {
        System.out.print("Enter value to insert: ");
        int value = sc.nextInt();

        Node newNode = new Node(value);
        newNode.next = head;
        head = newNode;
    }

    // Insert at End
    void insertAtEnd() {
        System.out.print("Enter value to insert: ");
        int value = sc.nextInt();

        Node newNode = new Node(value);

        if (head == null) {
            head = newNode;
            return;
        }

        Node temp = head;
        while (temp.next != null) {
            temp = temp.next;
        }
        temp.next = newNode;
    }

    // Insert at Position
    void insertAtPosition() {
        System.out.print("Enter value to insert: ");
        int value = sc.nextInt();

        System.out.print("Enter position: ");
        int pos = sc.nextInt();

        Node newNode = new Node(value);

        if (pos == 1) {
            newNode.next = head;
            head = newNode;
            return;
        }

        Node temp = head;
        for (int i = 1; i < pos - 1 && temp != null; i++) {
            temp = temp.next;
        }

        if (temp == null) {
            System.out.println("Invalid Position!");
            return;
        }

        newNode.next = temp.next;
        temp.next = newNode;
    }

    // Delete at Start
    void deleteAtStart() {
        if (head == null) {
            System.out.println("List is empty!");
            return;
        }
        head = head.next;
    }

    // Delete at End
    void deleteAtEnd() {
        if (head == null) {
            System.out.println("List is empty!");
            return;
        }

        if (head.next == null) {
            head = null;
            return;
        }

        Node temp = head;
        while (temp.next.next != null) {
            temp = temp.next;
        }
        temp.next = null;
    }

    // Delete at Position
    void deleteAtPosition() {
        System.out.print("Enter position to delete: ");
        int pos = sc.nextInt();

        if (head == null) {
            System.out.println("List is empty!");
            return;
        }

        if (pos == 1) {
            head = head.next;
            return;
        }

        Node temp = head;
        for (int i = 1; i < pos - 1 && temp != null; i++) {
            temp = temp.next;
        }

        if (temp == null || temp.next == null) {
            System.out.println("Invalid Position!");
            return;
        }

        temp.next = temp.next.next;
    }

    // Search for an element
    void search() {
        System.out.print("Enter value to search: ");
        int value = sc.nextInt();

        Node temp = head;
        int pos = 1;

        while (temp != null) {
            if (temp.data == value) {
                System.out.println("Value found at position: " + pos);
                return;
            }
            temp = temp.next;
            pos++;
        }

        System.out.println("Value not found!");
    }

    // Display the list
    void display() {
        if (head == null) {
            System.out.println("List is empty!");
            return;
        }

        Node temp = head;
        System.out.print("Linked List: ");

        while (temp != null) {
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        }
        System.out.println("NULL");
    }

    // Main menu
    public static void main(String[] args) {
        Program17 list = new Program17();
        Scanner sc = list.sc;

        while (true) {
            System.out.println("\n----- MENU -----");
            System.out.println("1. Insert at Start");
            System.out.println("2. Insert at End");
            System.out.println("3. Insert at Position");
            System.out.println("4. Delete at Start");
            System.out.println("5. Delete at End");
            System.out.println("6. Delete at Position");
            System.out.println("7. Search");
            System.out.println("8. Display");
            System.out.println("9. Exit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1: list.insertAtStart(); break;
                case 2: list.insertAtEnd(); break;
                case 3: list.insertAtPosition(); break;
                case 4: list.deleteAtStart(); break;
                case 5: list.deleteAtEnd(); break;
                case 6: list.deleteAtPosition(); break;
                case 7: list.search(); break;
                case 8: list.display(); break;
                case 9: System.exit(0);
                default: System.out.println("Invalid choice!");
            }
        }
    }
}
