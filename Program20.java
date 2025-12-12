import java.util.Scanner;

class Program20 {

    int top;
    int size;
    int[] stack;

    // Constructor
    Program20(int size) {
        this.size = size;
        stack = new int[size];
        top = -1;
    }

    // Check if stack is full
    boolean isFull() {
        return top == size - 1;
    }

    // Check if stack is empty
    boolean isEmpty() {
        return top == -1;
    }

    // Push operation
    void push(int data) {
        if (isFull()) {
            System.out.println("Stack Overflow! Cannot push " + data);
            return;
        }
        stack[++top] = data;
        System.out.println(data + " pushed into stack");
    }

    // Pop operation
    int pop() {
        if (isEmpty()) {
            System.out.println("Stack Underflow! Cannot pop.");
            return -1;
        }
        int popped = stack[top--];
        System.out.println(popped + " popped from stack");
        return popped;
    }

    // Display stack
    void display() {
        if (isEmpty()) {
            System.out.println("Stack is empty!");
            return;
        }

        System.out.println("Stack elements:");
        for (int i = top; i >= 0; i--) {
            System.out.println(stack[i]);
        }
    }

    // Main method
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter stack size: ");
        int size = sc.nextInt();

        Program20 st = new Program20(size);

        int choice;

        do {
            System.out.println("\n--- Stack Menu ---");
            System.out.println("1. Push");
            System.out.println("2. Pop");
            System.out.println("3. Check isEmpty");
            System.out.println("4. Check isFull");
            System.out.println("5. Display");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter value to push: ");
                    int val = sc.nextInt();
                    st.push(val);
                    break;

                case 2:
                    st.pop();
                    break;

                case 3:
                    System.out.println("isEmpty: " + st.isEmpty());
                    break;

                case 4:
                    System.out.println("isFull: " + st.isFull());
                    break;

                case 5:
                    st.display();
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
