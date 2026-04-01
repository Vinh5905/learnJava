package BaiTapMonJava.BaiTapThucHanh.BTTH2_23521793.Bai_3;

import BaiTapMonJava.BaiTapThucHanh.BTTH2_23521793.Bai_3.interfaces.Runable;
import BaiTapMonJava.BaiTapThucHanh.BTTH2_23521793.Bai_3.interfaces.Swimmable;
import BaiTapMonJava.BaiTapThucHanh.BTTH2_23521793.Bai_3.interfaces.Flyable;

public class ChimBoNong extends DongVat implements Runable, Swimmable, Flyable {
    public ChimBoNong(int maConVat, String ten, String moTaRieng) {
        super(maConVat, ten, "Co mo dai, rong, than hinh to lon", moTaRieng, "Khò khè");
    }

    public void chay() {
        System.out.println("Dang chay!");
    }

    public void boi() {
        System.out.println("Dang boi!");
    }

    public void bay() {
        System.out.println("Dang bay!");
    }
}
