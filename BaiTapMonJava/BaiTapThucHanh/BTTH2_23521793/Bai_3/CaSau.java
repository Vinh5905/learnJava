package BaiTapMonJava.BaiTapThucHanh.BTTH2_23521793.Bai_3;

import BaiTapMonJava.BaiTapThucHanh.BTTH2_23521793.Bai_3.interfaces.Crawlable;
import BaiTapMonJava.BaiTapThucHanh.BTTH2_23521793.Bai_3.interfaces.Swimmable;

public class CaSau extends DongVat implements Swimmable, Crawlable {
    public CaSau(int maConVat, String ten, String moTaRieng) {
        super(maConVat, ten, "Dong vat nguy hiem, song ca tren can va duoi nuoc", moTaRieng, "Ek ek ek");
    }

    public void boi() {
        System.out.println("Dang boi!");
    }

    public void bo() {
        System.out.println("Dang bo!");
    }
}
