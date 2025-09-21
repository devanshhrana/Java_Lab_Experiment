import java.util.Scanner;

public class E43 {
    int length, breadth;

    E43(int l, int b) {
        length = l;
        breadth = b;
    }

    int returnArea() {
        return length * breadth;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter length: ");
        int l = sc.nextInt();

        System.out.print("Enter breadth: ");
        int b = sc.nextInt();

        E43 rect = new E43(l, b);
        System.out.println("Area of Rectangle: " + rect.returnArea());

        System.out.println("Devansh, 24csu360");
        sc.close();
    }
}
