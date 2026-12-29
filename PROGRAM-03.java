import java.util.Scanner;

public class ArrayRotation {

    static void rotateLeft(int[] arr, int k) {
        int n = arr.length;
        k = k % n;

        reverse(arr, 0, k - 1);
        reverse(arr, k, n - 1);
        reverse(arr, 0, n - 1);
    }

    static void reverse(int[] arr, int start, int end) {
        while (start < end) {
            int temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;

            start++;
            end--;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter array size: ");
        int n = sc.nextInt();

        if (n <= 0) {
            System.out.println("Invalid array size");
            sc.close();
            return;
        }

        int[] arr = new int[n];

        System.out.println("Enter array elements:");

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.print("Enter rotation count: ");
        int k = sc.nextInt();

        System.out.print("Enter direction (L/R): ");
        char direction = Character.toUpperCase(sc.next().charAt(0));

        k = Math.floorMod(k, n);

        if (direction == 'L') {
            rotateLeft(arr, k);
        } else if (direction == 'R') {
            rotateLeft(arr, n - k);
        } else {
            System.out.println("Invalid direction");
            sc.close();
            return;
        }

        System.out.println("Rotated Array:");

        for (int num : arr) {
            System.out.print(num + " ");
        }

        sc.close();
    }
}
