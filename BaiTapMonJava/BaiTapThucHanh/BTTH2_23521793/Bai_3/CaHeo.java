package BaiTapMonJava.BaiTapThucHanh.BTTH2_23521793.Bai_3;

import BaiTapMonJava.BaiTapThucHanh.BTTH2_23521793.Bai_3.interfaces.Swimmable;

public class CaHeo extends DongVat implements Swimmable {
    public CaHeo(int maConVat, String ten, String moTaRieng) {
        super(maConVat, "Ca heo", ten, "Thong minh nhat duoi bien", moTaRieng, "Ek ek ek");
    }

    public void boi() {
        System.out.println("Dang boi!");
    }
}
