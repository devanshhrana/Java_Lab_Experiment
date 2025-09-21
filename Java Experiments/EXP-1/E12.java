import java.util.Scanner;

class MinutesToYMD {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Devansh, 24csu360");

        System.out.print("Enter total minutes: ");
        long minutes = sc.nextLong();

        long days = minutes / (60 * 24);
        long years = days / 365;
        days %= 365;
        long months = days / 30;
        days %= 30;

        System.out.println("Years: " + years + ", Months: " + months + ", Days: " + days);

        sc.close();
    }
}
