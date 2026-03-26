package BaiTapMonJava.BaiTapThucHanh.BTTH2_23521793.Bai_2;

public class HinhChuNhat extends TuGiac {

    public HinhChuNhat(ToaDo[] dsToaDo) {
        super(dsToaDo);
    }

    @Override
    public double tinhDienTich() {
        double canh1 = ToaDo.khoangCach2ToaDo(dsToaDo[0], dsToaDo[1]);
        double canh2 = ToaDo.khoangCach2ToaDo(dsToaDo[1], dsToaDo[2]);
        return canh1 * canh2;
    }
}
