import java.util.Scanner;
import java.util.Arrays;

public class Bai_7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Input for length of array A: ");
        int n = sc.nextInt();
        int[] arrA = new int[n];

        for (int i = 0; i < n; i++) {
            System.out.printf("Value of arrA[%d]: ", i);
            arrA[i] = sc.nextInt();
        }

        // Tao mang so nguyen B voi cac gia tri ngau nhien
        System.out.print("Input for length of array B: ");
        int m = sc.nextInt();

        int[] arrB = new int[m];
        for (int i = 0; i < m; i++) {
            arrB[i] = (int) (Math.random() * 100);
        }

        // Xuat toan bo phan tu B ra man hinh (su dung phuong thuc Arrays.toString)
        System.out.print("\nAll elements of array B: ");
        System.out.printf(Arrays.toString(arrB));

        // Tao mang C tu mang A
        int[] arrC = Arrays.copyOf(arrA, n);
        System.out.print("\nAll elements of array C (copy of A): ");
        System.out.print(Arrays.toString(arrC));

        // Thay the phan tu thu 1 den 3 cua mang C bang 3 phan tu cuoi cua mang B
        int length = 3;
        int sourcePos = 1;
        int desPos = arrB.length - length;
        System.arraycopy(arrB, sourcePos, arrC, desPos, length);
        System.out.print("\narrC after changed: " + Arrays.toString(arrC));

        // Sap xep mang C tang dan va xuat ra man hinh
        Arrays.sort(arrC);
        System.out.print("\narrC after ascending ordered: " + Arrays.toString(arrC));

        sc.close();
    }

}
