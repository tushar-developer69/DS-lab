import java.util.Scanner;

class Program8 {

    // Recursive function to print numbers from 1 to n
    static void printNumbers(int i, int n) {
        if (i > n) {
            return;  // base case
        }
        System.out.print(i + " ");
        printNumbers(i + 1, n);  // recursive call
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter value of n: ");
        int n = sc.nextInt();

        System.out.println("Numbers from 1 to " + n + ":");
        printNumbers(1, n);
    }
}
