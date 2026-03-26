import java.util.Scanner;
import java.util.concurrent.ThreadLocalRandom;
import java.util.Arrays;

public class Bai_9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Number of citizens: ");
        int numOfCitizens = sc.nextInt();

        int[] listCitizens = new int[numOfCitizens];
        int[] listContactees = new int[numOfCitizens];

        for (int i = 0; i < numOfCitizens; i++) {
            listCitizens[i] = i;
            listContactees[i] = i;
        }

        for (int i = numOfCitizens - 1; i > 0; i--) {
            int j = ThreadLocalRandom.current().nextInt(0, i + 1);
            
            int temp = listContactees[i];
            listContactees[i] = listContactees[j];
            listContactees[j] = temp;
        }

        System.out.printf("\n%10s", "Id");
        for (int i = 0; i < numOfCitizens; i++) {
            System.out.printf("%5d", listCitizens[i]);
        }
        System.out.printf("\n%10s", "Contactee");
        for (int i = 0; i < numOfCitizens; i++) {
            System.out.printf("%5d", listContactees[i]);
        }
        System.out.print("\n--------------");

        boolean[] wasGrouped = new boolean[numOfCitizens];
        Arrays.fill(wasGrouped, false);

        int group = -1;

        while (true) {
            int index = -1;
            for (int i = 0; i < numOfCitizens; i++) {
                if (wasGrouped[i] == false) {
                    index = i;
                    wasGrouped[index] = true;
                    break;
                }
            }

            if (index == -1) {
                break;
            }

            group += 1;
            System.out.printf("\nGroup %d: ", group);

            int sum = listCitizens[index] - listContactees[index];
            while (true) {
                System.out.printf("%d ", index);

                if (sum != 0) {
                    index = listContactees[index];
                    sum = sum + listCitizens[index] - listContactees[index];
                    wasGrouped[index] = true;
                } else {
                    break;
                }
            }
        }

        sc.close(); 
    }
}
