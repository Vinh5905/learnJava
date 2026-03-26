package BaiTapMonJava.BaiTapThucHanh.BTTH2_23521793.Bai_2;

public class HinhVuong extends TuGiac {
    
    public HinhVuong(ToaDo[] dsToaDo) {
        super(dsToaDo);
    }
    
    @Override
    public double tinhDienTich() {
        double canh = ToaDo.khoangCach2ToaDo(dsToaDo[0], dsToaDo[1]);
        return Math.pow(canh, 2);
    }

}

