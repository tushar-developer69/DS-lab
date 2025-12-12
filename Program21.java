import java.util.Scanner;

class Program21 {

    int front, rear, size, count;
    int[] queue;

    // Constructor
    Program21(int size) {
        this.size = size;
        queue = new int[size];
        front = 0;
        rear = -1;
        count = 0;
    }

    // Check if queue is full
    boolean isFull() {
        return count == size;
    }

    // Check if queue is empty
    boolean isEmpty() {
        return count == 0;
    }

    // Enqueue (Push)
    void enqueue(int data) {
        if (isFull()) {
            System.out.println("Queue is Full! Cannot insert " + data);
            return;
        }
        rear = (rear + 1) % size;
        queue[rear] = data;
        count++;
        System.out.println(data + " inserted into Circular Queue");
    }

    // Dequeue (Pop)
    int dequeue() {
        if (isEmpty()) {
            System.out.println("Queue is Empty! Cannot delete.");
            return -1;
        }

        int item = queue[front];
        front = (front + 1) % size;
        count--;
        System.out.println(item + " deleted from Circular Queue");
        return item;
    }

    // Display queue
    void display() {
        if (isEmpty()) {
            System.out.println("Queue is empty!");
            return;
        }

        System.out.println("Circular Queue elements:");
        int i = front;
        for (int c = 0; c < count; c++) {
            System.out.print(queue[i] + " ");
            i = (i + 1) % size;
        }
        System.out.println();
    }

    // Main method
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter size of Circular Queue: ");
        int size = sc.nextInt();

        Program21 cq = new Program21(size);

        int choice;

        do {
            System.out.println("\n--- Circular Queue Menu ---");
            System.out.println("1. Enqueue (Push)");
            System.out.println("2. Dequeue (Pop)");
            System.out.println("3. Check isEmpty");
            System.out.println("4. Check isFull");
            System.out.println("5. Display");
            System.out.println("6. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter value to insert: ");
                    int val = sc.nextInt();
                    cq.enqueue(val);
                    break;

                case 2:
                    cq.dequeue();
                    break;

                case 3:
                    System.out.println("isEmpty: " + cq.isEmpty());
                    break;

                case 4:
                    System.out.println("isFull: " + cq.isFull());
                    break;

                case 5:
                    cq.display();
                    break;

                case 6:
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 6);

        sc.close();
    }
}
