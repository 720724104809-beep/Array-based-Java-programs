import java.util.Scanner;

public class SecondLargestSmallest {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter array size: ");
        int n = sc.nextInt();

        if (n < 2) {
            System.out.println("Enter at least 2 elements");
            sc.close();
            return;
        }

        int[] arr = new int[n];

        System.out.println("Enter array elements:");

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        Integer largest = null;
        Integer secondLargest = null;
        Integer smallest = null;
        Integer secondSmallest = null;

        for (int num : arr) {

            if (largest == null || num > largest) {
                secondLargest = largest;
                largest = num;
            } else if (num != largest &&
                       (secondLargest == null || num > secondLargest)) {
                secondLargest = num;
            }

            if (smallest == null || num < smallest) {
                secondSmallest = smallest;
                smallest = num;
            } else if (num != smallest &&
                       (secondSmallest == null || num < secondSmallest)) {
                secondSmallest = num;
            }
        }

        if (secondLargest == null) {
            System.out.println("No second distinct largest or smallest");
        } else {
            System.out.println("Second Largest: " + secondLargest);
            System.out.println("Second Smallest: " + secondSmallest);
        }

        sc.close();
    }
}
