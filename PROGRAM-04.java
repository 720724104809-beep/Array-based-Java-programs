import java.util.Scanner;

public class MissingNumbers {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter maximum number N: ");
        int n = sc.nextInt();

        if (n < 1) {
            System.out.println("Invalid range");
            sc.close();
            return;
        }

        boolean[] present = new boolean[n + 1];

        System.out.print("Enter number of array elements: ");
        int size = sc.nextInt();

        System.out.println("Enter array elements:");

        for (int i = 0; i < size; i++) {
            int num = sc.nextInt();

            if (num >= 1 && num <= n) {
                present[num] = true;
            }
        }

        System.out.println("Missing Numbers:");

        boolean found = false;

        for (int i = 1; i <= n; i++) {
            if (!present[i]) {
                System.out.print(i + " ");
                found = true;
            }
        }

        if (!found) {
            System.out.println("No missing numbers");
        }

        sc.close();
    }
}
