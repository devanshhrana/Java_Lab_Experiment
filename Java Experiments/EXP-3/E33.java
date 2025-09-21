import java.util.Scanner;

class E33 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Devansh, 24csu360");


        System.out.print("Enter size of array: ");
        int n = sc.nextInt();
        int[] arr = new int[n];

        System.out.println("Enter " + n + " elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int evenCount = 0, oddCount = 0;
        System.out.println("Array length: " + n);
        System.out.print("Array elements: ");
        for (int i : arr) {
            System.out.print(i + " ");
        }

        System.out.print("\nEven elements: ");
        for (int i : arr) {
            if (i % 2 == 0) {
                System.out.print(i + " ");
                evenCount++;
            }
        }

        System.out.print("\nOdd elements: ");
        for (int i : arr) {
            if (i % 2 != 0) {
                System.out.print(i + " ");
                oddCount++;
            }
        }

        System.out.println("\nNumber of even elements: " + evenCount);
        System.out.println("Number of odd elements: " + oddCount);

        sc.close();
    }
}
