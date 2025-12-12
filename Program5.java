import java.util.*;

public class Program5 {

    // Recursive method
    static long factorialRecursive(int n) {
        if (n == 0 || n == 1)
            return 1;
        return n * factorialRecursive(n - 1);
    }

   

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int n = sc.nextInt();

        // Using recursion
        long rec = factorialRecursive(n);
        System.out.println("Factorial using Recursion: " + rec);

    }
}
