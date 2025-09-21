import java.util.Scanner;

public class E44 {
    int real;
    int imag;

    void input(int r, int i) {
        real = r;
        imag = i;
    }

    void add(E44 c1, E44 c2) {
        int r = c1.real + c2.real;
        int i = c1.imag + c2.imag;
        System.out.println("Sum = " + r + " + " + i + "i");
    }

    void subtract(E44 c1, E44 c2) {
        int r = c1.real - c2.real;
        int i = c1.imag - c2.imag;
        System.out.println("Difference = " + r + " + " + i + "i");
    }

    void multiply(E44 c1, E44 c2) {
        int r = (c1.real * c2.real) - (c1.imag * c2.imag);
        int i = (c1.real * c2.imag) + (c1.imag * c2.real);
        System.out.println("Product = " + r + " + " + i + "i");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        E44 c1 = new E44();
        E44 c2 = new E44();
        E44 result = new E44();

        System.out.print("Enter real part of first number: ");
        int r1 = sc.nextInt();
        System.out.print("Enter imaginary part of first number: ");
        int i1 = sc.nextInt();
        c1.input(r1, i1);

        System.out.print("Enter real part of second number: ");
        int r2 = sc.nextInt();
        System.out.print("Enter imaginary part of second number: ");
        int i2 = sc.nextInt();
        c2.input(r2, i2);

        result.add(c1, c2);
        result.subtract(c1, c2);
        result.multiply(c1, c2);

        System.out.println("Devansh, 24csu360");
        sc.close();
    }
}
