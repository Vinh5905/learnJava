import java.util.Scanner;

public class Bai_4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Input of n: ");
        int n = sc.nextInt();

        if (n < 0) {
            System.out.print("n must be positive integer.");
            sc.close();
            return;
        }

        // 1. Liet ke cac uoc so cua n
        int count_divisors = 0;

        for (int i = 1; i * i <= n; i++) {
            if (n % i == 0) {
                if (i * i == n) {
                    count_divisors += 1;
                } else {
                    count_divisors += 2;
                }
            }
        }

        int[] divisors = new int[count_divisors];
        int index = 0;
        for (int i = 1; i * i <= n; i++) {
            if (n % i == 0) {
                divisors[index++] = i;
            }
        }

        // lay not phan n/i
        int count_current_divisors = index;
        for (int i = count_current_divisors - 1; i >= 0; i--) {
            if (divisors[i] * divisors[i] == n) continue;
            divisors[index++] = n / divisors[i];
        }

        // in mang
        System.out.print("\nAll divisors of n: ");
        for (int i = 0; i < index; i++) {
            System.out.printf("%d ", divisors[i]);
        }


        // 2. Cho biet n co bao nhieu chu so
        int copy_of_n_2 = n;
        int count_digits = 0;

        while (copy_of_n_2 != 0) {
            count_digits += 1;
            copy_of_n_2 /= 10;
        }

        System.out.printf("\nCount digits of n: %d", count_digits);

        // 3. Kiem tra n phai la so doi xung khong
        int[] digit_values = new int[count_digits];
        int index_digit_values = 0;
        int copy_of_n_3 = n;
        boolean is_symmetric_number = true;

        while (copy_of_n_3 != 0) {
            digit_values[index_digit_values++] = copy_of_n_3 % 10;
            copy_of_n_3 /= 10;
        }

        for (int i = 0; i < index_digit_values / 2; i++) {
            if (digit_values[i] != digit_values[index_digit_values - 1 - i]) {
                is_symmetric_number = false;
                break;
            }
        }

        if (is_symmetric_number == true) {
            System.out.print("\nThis is a Symmetric number.");
        } else {
            System.out.print("\nThis is NOT a Symmetric number.");
        }

        // 4. Kiem tra n la so chinh phuong khong
        boolean is_square_number = false;
        for (int i = 1; i * i <= n; i++) {
            if (i * i == n) {
                is_square_number = true;
                break;
            }
        }

        if (is_square_number == true) {
            System.out.print("\nThis is a Square number.");
        } else {
            System.out.print("\nThis is NOT a Square number.");
        }

        sc.close();
    }
}
