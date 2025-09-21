public class E42 {
    int a, b, c;

    E42() {
        a = 3;
        b = 4;
        c = 5;
    }

    double getPerimeter() {
        return a + b + c;
    }

    double getArea() {
        double s = getPerimeter() / 2.0;
        return Math.sqrt(s * (s - a) * (s - b) * (s - c));
    }

    public static void main(String[] args) {
        E42 t = new E42();
        System.out.println("Perimeter: " + t.getPerimeter());
        System.out.println("Area: " + t.getArea());

        System.out.println("Devansh, 24csu360");
    }
}
