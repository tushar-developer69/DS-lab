import java.util.*;
class Program1{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        
        System.out.print("Enter size of array: ");
        int n = sc.nextInt();

        int arr[] = new int[100]; 
        System.out.println("Enter " + n + " elements:");

        
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        
        System.out.print("\nEnter element to insert: ");
        int element = sc.nextInt();

        System.out.print("Enter position (0 to " + n + "): ");
        int pos = sc.nextInt();

        
        for (int i = n; i > pos; i--) {
            arr[i] = arr[i - 1];
        }

        arr[pos] = element;
        n++; 

        System.out.println("\nArray after insertion:");
        for (int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
        }

        
        System.out.print("\n\nEnter position to delete (0 to " + (n - 1) + "): ");
        int delPos = sc.nextInt();

        
        for (int i = delPos; i < n - 1; i++) {
            arr[i] = arr[i + 1];
        }

        n--; 

        System.out.println("\nArray after deletion:");
        for (int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
        }

        sc.close();
    }
}


