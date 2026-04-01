package BaiTapMonJava.BaiTapThucHanh.BTTH2_23521793.Bai_3;

import BaiTapMonJava.BaiTapThucHanh.BTTH2_23521793.Bai_3.interfaces.Crawlable;
import BaiTapMonJava.BaiTapThucHanh.BTTH2_23521793.Bai_3.interfaces.Swimmable;

public class CaSau extends DongVat implements Swimmable, Crawlable {
    public CaSau(int maConVat, String ten, String moTaRieng) {
        super(maConVat, "CaSau", ten, "Song tren can va duoi nuoc", moTaRieng, "rít-gầm gừ");
    }

    public void boi() {
        System.out.println("Dang boi!");
    }

    public void bo() {
        System.out.println("Dang bo!");
    }
}
