package BaiTapMonJava.BaiTapThucHanh.BTTH2_23521793.Bai_3;

public class Chuong {
    private int maChuong;
    private int soDongVat = 0;
    private DongVat[] dsDongVat;
    private int MAX_DONG_VAT = 20;

    public Chuong(int maChuong) {
        this.maChuong = maChuong;
        this.dsDongVat = new DongVat[MAX_DONG_VAT];
    }

    public void addNhieuDongVat(DongVat[] dvs) {
        if (dvs == null) return;

        if ((soDongVat + dvs.length) > MAX_DONG_VAT) {
            System.out.println("Khong the them toan bo " + dvs.length + " con vat!");
            return;
        }

        for (int i = 0; i < dvs.length; i++) {
            addMotDongVat(dvs[i]);
        }
    }

    public void addMotDongVat(DongVat dv) {
        if (soDongVat >= MAX_DONG_VAT) {
            System.out.println("Chuong da day!");
            return;
        }

        for (int i = 0; i < MAX_DONG_VAT; i++) {
            if (dsDongVat[i] == null) {
                this.dsDongVat[i] = dv;
                soDongVat++;
                return;
            }
        }
    }

    public int viTriDongVatTrongDs(int maConVat) {
        for (int i = 0; i < MAX_DONG_VAT; i++) {
            if (dsDongVat[i] != null) {
                if (dsDongVat[i].getMaConVat() == maConVat) {
                    return i;
                }
            }
        }

        return -1;
    }

    public void deleteNhieuDongVat(int[] maConVats) {
        if (maConVats == null) return;

        for (int i = 0; i < maConVats.length; i++) {
            int viTriTrongDs = viTriDongVatTrongDs(maConVats[i]);
            if (viTriTrongDs != -1) {
                dsDongVat[viTriTrongDs] = null;
                soDongVat--;
            }
        }
    }

    public void deleteMotDongVat(int maConVat) {
        int viTriTrongDs = viTriDongVatTrongDs(maConVat);
        if (viTriTrongDs != -1) {
            dsDongVat[viTriTrongDs] = null;
            soDongVat--;
        }
    }
}
