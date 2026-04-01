package BaiTapMonJava.BaiTapThucHanh.BTTH2_23521793.Bai_3;

import BaiTapMonJava.BaiTapThucHanh.BTTH2_23521793.Bai_3.interfaces.Runable;

public class Cho extends DongVat implements Runable {
    public Cho(int maConVat, String ten, String moTaRieng) {
        super(maConVat, ten, "Dong vat trung thanh nhat voi con nguoi", moTaRieng, "Gau gau");
    }

    public void chay() {
        System.out.println("Dang chay!");
    }
}
