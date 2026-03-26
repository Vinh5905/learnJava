import java.util.Scanner;

public class Bai_8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Which level do you want to play?");
        System.out.println("1. (0, 9)");
        System.out.println("2. (0, 99)");
        System.out.println("3. (0, 999)");

        System.out.print("\nChoose level: ");
        int level = sc.nextInt();

        if (level < 1 && level > 3) {
            System.out.println("\nPlease select levels listed above!!");
            sc.close();
            return;
        }

        int min = 0;
        int max = Math.powExact(10, level) - 1;

        int result = (int) (Math.random() * Math.powExact(10, level));

        while (true) {
            System.out.printf("\nValue in range [%d, %d] ?", min, max);
            System.out.printf("\nYour value: ");
            int valueByUser = sc.nextInt();

            if (valueByUser < min || valueByUser > max) {
                System.out.println("Out of range. Try again?");
                continue;
            }

            if (valueByUser > result) {
                System.out.println("Too large.");
                max = valueByUser - 1;
            } else if (valueByUser < result) {
                System.out.println("Too small.");
                min = valueByUser + 1;
            } else {
                System.out.println("Bingo.");
                sc.close();
                return;
            }
        }

    }
}
