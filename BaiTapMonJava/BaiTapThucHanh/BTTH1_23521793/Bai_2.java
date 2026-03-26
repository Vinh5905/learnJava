import java.util.Scanner;

public class Bai_2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Value of n : ");
        int n = sc.nextInt();
        System.out.print("Value of x : ");
        int x = sc.nextInt();

        double sum = 0;
        int tuSo = 1;

        for (int i = 1; i <= n; i++) {
            tuSo *= x;
            int mauSo = i * (i + 1);

            sum += (double) (2 * tuSo) / mauSo;
        }

        System.out.printf("Sum of S(%d): %.4f", n, sum);

        sc.close();
    }
}
