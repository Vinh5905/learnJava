import java.util.Scanner;

public class Bai_5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Input of string s1: ");
        String s1 = sc.nextLine();
        System.out.print("Input of string s2: ");
        String s2 = sc.nextLine();

        // 1. Cho biet tong chieu dai 2 chuoi s1 va s2
        int s1_length = s1.length();
        int s2_length = s2.length();
        int sum_length = s1_length + s2_length;
        System.out.printf("\nSum of length s1 and s2: %d", sum_length);

        // 2. Lay 3 ky tu dau tien cua chuoi s1
        String first_3_chars_s1 = s1.substring(0, 3);
        System.out.printf("\nFirst 3 chars of s1: %s", first_3_chars_s1);

        // 3. Lay 3 ky tu cuoi cua chuoi s2
        String last_3_chars_s2 = s2.substring(s2_length - 3, s2_length);
        System.out.printf("\nLast 3 chars of s2: %s", last_3_chars_s2);

        // 4. Lay ky tu thu 6 cua chuoi s1
        if (s1_length > 6) {
            char char_6th_in_s1 = s1.charAt(6 - 1);
            System.out.printf("\nCharacter 6th in s1: %c", char_6th_in_s1);
        } else {
            System.out.print("\ns1 length is NOT larger than 6.");
        }

        // 5. Kiem tra 2 chuoi s1 va s2 co bang nhau khong
        if (s1.equals(s2)) {
            System.out.print("\ns1 and s2 is Equal");
        } else {
            System.out.print("\ns1 and s2 is NOT Equal");
        }

        // 6. Cho biet s2 co xuat hien trong s1 hay khong? Neu co thi do la vi tri nao?
        int index_start_s2_in_s1 = s1.indexOf(s2);
        if (index_start_s2_in_s1 == -1) {
            System.out.print("\ns2 NOT in s1");
        } else {
            int index_end_s2_in_s1 = index_start_s2_in_s1 + s2_length;
            System.out.printf("\nThe position of s2 within s1: [%d, %d)", index_start_s2_in_s1, index_end_s2_in_s1);
        }

        sc.close();
    }
}
