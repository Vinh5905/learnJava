package BaiTapMonJava.BaiTapThucHanh.BTTH2_23521793.Bai_3;

public class DongVat {
    private int maConVat;
    private String ten;
    private String moTa;
    private String moTaRieng;
    private String tiengKeu;

    public DongVat(int maConVat, String ten, String moTa, String moTaRieng, String tiengKeu) {
        this.maConVat = maConVat;
        this.ten = ten;
        this.moTa = moTa;
        this.moTaRieng = moTaRieng;
        this.tiengKeu = tiengKeu;
    }

    public int getMaConVat() {
        return this.maConVat;
    }
}
