package BaiTapMonJava.BaiTapThucHanh.BTTH2_23521793.Bai_3;

public class DongVat {
    private int maConVat;
    private String loaiDongVat;
    private String ten;
    private String moTa;
    private String moTaRieng;
    private String tiengKeu;

    public DongVat(int maConVat, String loaiDongVat, String ten, String moTa, String moTaRieng, String tiengKeu) {
        this.maConVat = maConVat;
        this.loaiDongVat = loaiDongVat;
        this.ten = ten;
        this.moTa = moTa;
        this.moTaRieng = moTaRieng;
        this.tiengKeu = tiengKeu;
    }

    public int getMaConVat() {
        return this.maConVat;
    }

    public String toString() {
        return String.format("| %5d | %20s | %20s | %-30s | %-30s | %-10s", maConVat, loaiDongVat, ten, moTa, moTaRieng, tiengKeu);
    }
}
