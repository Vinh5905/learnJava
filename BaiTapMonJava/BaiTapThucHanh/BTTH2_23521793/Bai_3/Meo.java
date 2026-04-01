package BaiTapMonJava.BaiTapThucHanh.BTTH2_23521793.Bai_3;

import BaiTapMonJava.BaiTapThucHanh.BTTH2_23521793.Bai_3.interfaces.Runable;

public class Meo extends DongVat implements Runable {
    public Meo(int maConVat, String ten, String moTaRieng) {
        super(maConVat, ten, "Rat quan con nguoi, va rat de thuong", moTaRieng, "Meo meo");
    }

    public void chay() {
        System.out.println("Dang chay!");
    }
}
