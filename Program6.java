import java.util.Scanner;

public class Program6 {

    // Recursive function 
    static int fibonacciRec(int n) {
        if (n <= 1)
            return n;
        return fibonacciRec(n - 1) + fibonacciRec(n - 2);
    }

    // Iterative method 
    static void fibonacciIter(int limit) {
        int a = 0, b = 1;

        System.out.print("Fibonacci (Iteration): ");
        while (a <= limit) {
            System.out.print(a + " ");
            int next = a + b;
            a = b;
            b = next;
        }
        System.out.println();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the limit: ");
        int limit = sc.nextInt();

        // Iteration output
        fibonacciIter(limit);

        // Recursion output
        System.out.print("Fibonacci (Recursion): ");
        int i = 0;
        while (true) {
            int term = fibonacciRec(i);
            if (term > limit)
                break;
            System.out.print(term + " ");
            i++;
        }
        System.out.println();
    }
}
