package BaiTapMonJava.BaiTapThucHanh.BTTH2_23521793.Bai_2;

public class TamGiac extends DaGiac {
    public TamGiac() {
        super(3);
    }

    public TamGiac(ToaDo[] dsToaDo) {
        super(3, dsToaDo);
    }

    @Override
    public double tinhDienTich() {
        double a = ToaDo.khoangCach2ToaDo(dsToaDo[0], dsToaDo[1]);
        double b = ToaDo.khoangCach2ToaDo(dsToaDo[1], dsToaDo[2]);
        double c = ToaDo.khoangCach2ToaDo(dsToaDo[2], dsToaDo[0]);

        double p = (a + b + c) / 2;
        
        double dienTich = Math.sqrt(p * (p - a) * (p - b) * (p - c));

        return dienTich;
    }
}
