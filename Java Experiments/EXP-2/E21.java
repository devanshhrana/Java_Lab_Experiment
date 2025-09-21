import java.util.Scanner;

class PatternPrinting {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Devansh, 24csu360");

        System.out.println("1. Pyramid");
        System.out.println("2. Left Triangle");
        System.out.println("3. Right Triangle");
        System.out.println("4. Rhombus");
        System.out.print("Choose pattern: ");
        int choice = sc.nextInt();

        System.out.print("Enter number of rows: ");
        int n = sc.nextInt();

        switch (choice) {
            case 1: pyramid(n); break;
            case 2: leftTriangle(n); break;
            case 3: rightTriangle(n); break;
            case 4: rhombus(n); break;
            default: System.out.println("Invalid choice!");
        }

        sc.close();
    }

    static void pyramid(int n) {
        for (int i = 1; i <= n; i++) {
            for (int j = i; j < n; j++) System.out.print(" ");
            for (int j = 1; j <= (2 * i - 1); j++) System.out.print("*");
            System.out.println();
        }
    }

    static void leftTriangle(int n) {
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) System.out.print("*");
            System.out.println();
        }
    }

    static void rightTriangle(int n) {
        for (int i = 1; i <= n; i++) {
            for (int j = i; j < n; j++) System.out.print(" ");
            for (int j = 1; j <= i; j++) System.out.print("*");
            System.out.println();
        }
    }

    static void rhombus(int n) {
        for (int i = 1; i <= n; i++) {
            for (int j = i; j < n; j++) System.out.print(" ");
            for (int j = 1; j <= n; j++) System.out.print("*");
            System.out.println();
        }
    }
}
