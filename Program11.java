import java.util.Scanner;

class Program11 {

    // Function to find first occurrence
    static int firstOccurrence(int[] arr, int x) {
        int left = 0, right = arr.length - 1, result = -1;

        while (left <= right) {
            int mid = left + (right - left) / 2;

            if (arr[mid] == x) {
                result = mid;      // possible answer
                right = mid - 1;   // go left for first occurrence
            }
            else if (arr[mid] < x) {
                left = mid + 1;
            }
            else {
                right = mid - 1;
            }
        }
        return result;
    }

    // Function to find last occurrence
    static int lastOccurrence(int[] arr, int x) {
        int left = 0, right = arr.length - 1, result = -1;

        while (left <= right) {
            int mid = left + (right - left) / 2;

            if (arr[mid] == x) {
                result = mid;      // possible answer
                left = mid + 1;    // go right for last occurrence
            }
            else if (arr[mid] < x) {
                left = mid + 1;
            }
            else {
                right = mid - 1;
            }
        }
        return result;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter size of array: ");
        int n = sc.nextInt();

        int[] arr = new int[n];

        System.out.println("Enter sorted array elements (with duplicates allowed): ");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.print("Enter element x to find: ");
        int x = sc.nextInt();

        int first = firstOccurrence(arr, x);
        int last  = lastOccurrence(arr, x);

        if (first != -1) {
            System.out.println("First occurrence of " + x + " is at index: " + first);
            System.out.println("Last occurrence of " + x + " is at index: " + last);
        } else {
            System.out.println(x + " not found in the array.");
        }
    }
}
