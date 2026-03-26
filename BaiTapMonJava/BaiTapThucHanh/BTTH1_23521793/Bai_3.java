import java.util.Scanner;

public class Bai_3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Input values for 3 sides of triangle.\n");
        System.out.print("Value of a: ");
        double a = sc.nextDouble();
        System.out.print("Value of b: ");
        double b = sc.nextDouble();
        System.out.print("Value of c: ");
        double c = sc.nextDouble();

        if (((a + b) <= c) || ((a + c) <= b) || ((b + c) <= a)) {
            System.out.print("This is not triangle.");
            sc.close();
            return;
        }

        double perimeter = a + b + c;

        double half_p = perimeter / 2;
        double area = Math.sqrt(half_p * (half_p - a) * (half_p - b) * (half_p - c));

        System.out.printf("Perimeter of triangle: %.4f\n", perimeter);
        System.out.printf("Area of trigangle: %.4f\n", area);

        sc.close();
    }
}
