package BaiTapMonJava.BaiTapThucHanh.BTTH2_23521793.Bai_2;

public class TuGiac extends DaGiac {
    public TuGiac() {
        super(4);
    }

    public TuGiac(ToaDo[] dsToaDo) {
        super(4, dsToaDo);
    }

    public double tinhDienTich() {
        double tong1 = 0;
        double tong2 = 0;

        for (int i = 0; i < soDinh; i++) {
            ToaDo hienTai = dsToaDo[i];
            ToaDo tiepTheo = dsToaDo[(i + 1) % soDinh];

            tong1 += hienTai.getX() * tiepTheo.getY();
            tong2 += hienTai.getY() * tiepTheo.getX();
        }

        return Math.abs(tong1 - tong2) / 2.0;
    }
}
