package BaiTapMonJava.BaiTapThucHanh.BTTH2_23521793.Bai_1;

public class SinhVien {
    private String MSSV;
    private String hoTen;
    private double diemGiaiTich;
    private double diemVatLy;
    private double diemNhapMonLT;
    private double diemTrungBinh; // = TB 3 môn GT, VL, NMLT

    public SinhVien(String MSSV, String hoTen, double diemGiaiTich, double diemVatLy, double diemNhapMonLT) {
        this.MSSV = MSSV;
        this.hoTen = hoTen;
        this.diemGiaiTich = diemGiaiTich;
        this.diemVatLy = diemVatLy;
        this.diemNhapMonLT = diemNhapMonLT;
        this.diemTrungBinh = (diemGiaiTich + diemVatLy + diemNhapMonLT) / 3;
    }

    public double getDiemNhapMonLT() {
        return Math.round(diemNhapMonLT * 100) / 100;
    }

    public double getDiemTrungBinh() {
        return Math.round(diemTrungBinh * 100) / 100;
    }

    public static void printHeader() {
        System.out.println(
            String.format("| %-10s | %-20s | %10s | %10s | %10s | %10s |\n", 
            "MSSV", "HoTen", "GiaiTich", "VatLy", "NMLT", "DTB")
        );
    }

    @Override
    public String toString() {
        return String.format("| %-10s | %-20s | %10.2f | %10.2f | %10.2f | %10.2f |", 
            MSSV, hoTen, diemGiaiTich, diemVatLy, diemNhapMonLT, diemTrungBinh);
    }
}
