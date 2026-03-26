import java.util.Scanner;
import java.util.Calendar;
import java.util.Date;
import java.text.SimpleDateFormat;

public class Bai_6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        SimpleDateFormat df = new SimpleDateFormat("dd/MM/yyyy");
        df.setLenient(false);

        Calendar cal_a = Calendar.getInstance();
        Calendar cal_b = Calendar.getInstance(); 

        try {
            System.out.print("Input for day a (dd/MM/yyyy): ");
            String input_a = sc.nextLine();
    
            Date date_a = df.parse(input_a);
            cal_a.setTime(date_a);

            System.out.print("Input for day b (dd/MM/yyyy): ");
            String input_b = sc.nextLine();
    
            Date date_b = df.parse(input_b);
            cal_b.setTime(date_b);


        } catch (Exception e) {
            System.out.print("Format is not valid!");
            sc.close();
            return;
        }

        // So sanh 2 ngay a va b
        if (cal_a.after(cal_b)) {
            System.out.printf("\n%1$td/%1$tm/%1$tY is after %2$td/%2$tm/%2$tY", cal_a, cal_b);
        } else {
            System.out.printf("\n%1$td/%1$tm/%1$tY is after %2$td/%2$tm/%2$tY", cal_b, cal_a);
        }

        // In ra ngay truoc va ngay tiep theo cua a
        Calendar yesterday = (Calendar) cal_a.clone();
        yesterday.add(Calendar.DAY_OF_MONTH, -1);

        Calendar tomorrow = (Calendar) cal_a.clone();
        tomorrow.add(Calendar.DAY_OF_MONTH, 1);

        System.out.printf("\nBefore day %1$td/%1$tm/%1$tY: %2$td/%2$tm/%2$tY", cal_a, yesterday);
        System.out.printf("\nAfter day %1$td/%1$tm/%1$tY: %2$td/%2$tm/%2$tY", cal_a, tomorrow);

        // Cho biet a la ngay thu may trong nam
        int day_of_year_of_a = cal_a.get(Calendar.DAY_OF_YEAR);
        System.out.printf("\nNumber of day in year of %1$td/%1$tm/%1$tY: %2$d", cal_a, day_of_year_of_a);

        // Cho biet thang chua a co bao nhieu ngay
        int numOfDayInMonth = cal_a.getActualMaximum(Calendar.DAY_OF_MONTH);
        System.out.printf("\nNumber of day in month of %1$td/%1$tm/%1$tY: %2$d", cal_a, numOfDayInMonth);

        // Cho biet nam chua a co phai nam nhuan khong
        if (cal_a.getActualMaximum(Calendar.DAY_OF_YEAR) == 366) {
            System.out.printf("\nYear of %1$td/%1$tm/%1$tY is leap year!", cal_a);
        } else {
            System.out.printf("\nYear of %1$td/%1$tm/%1$tY is NOT leap year!", cal_a);
        }

        sc.close();
    }
}
