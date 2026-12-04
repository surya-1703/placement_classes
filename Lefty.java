
import java.util.Scanner;

public class Lefty{

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the size of array:");
        int n = sc.nextInt();

        System.out.println("Enter the number of rotations:");
        int d = sc.nextInt();

        int[] arr = new int[n];

        System.out.println("Enter the array elements:");

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.println("Original Array:");

        for (int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
        }

        d = d % n;

        System.out.println("\nArray after " + d + " left rotations:");

        for (int i = 0; i < n; i++) {
            System.out.print(arr[(i + d) % n] + " ");
        }

        System.out.println();

        sc.close();
    }
}
