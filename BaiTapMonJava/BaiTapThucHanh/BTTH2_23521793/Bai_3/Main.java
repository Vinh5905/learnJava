package BaiTapMonJava.BaiTapThucHanh.BTTH2_23521793.Bai_3;
public class Main {
    public static void main(String[] args) {
        // 1. Khởi tạo Vườn thú
        VuonThu myZoo = new VuonThu();

        // 2. Tạo các chuồng mới
        System.out.println("--- KHOI TAO VUON THU ---");
        myZoo.addChuong(101); // Chuồng thú cưng
        myZoo.addChuong(102); // Chuồng thú dữ
        
        // 3. Tạo một số động vật cụ thể
        DongVat c1 = new Cho(1, "Ki Ki", "lông trắng");
        DongVat c2 = new Cho(2, "Lucky", "lông đen, chân ngắn");
        DongVat m1 = new Meo(3, "Lu Lu", "mèo tam thể");
        DongVat cs1 = new CaSau(5, "Bijan", "cá sấu Nam Mỹ");
        DongVat h1 = new Ho(10, "Lision", "bờm dày");
        
        // 4. Tạo chuồng demo
        Chuong chuong1 = myZoo.getChuongBangMa(101); 
        Chuong chuong2 = myZoo.getChuongBangMa(102);

        if (chuong1 != null) {
            chuong1.addMotDongVat(c1);
            chuong1.addMotDongVat(c2);
        }
        if (chuong2 != null) {
            chuong2.addMotDongVat(h1);
        }

        // 5. In thông tin kiểm tra
        System.out.println("\n-------------------- THONG TIN CHI TIET --------------------");
        myZoo.printVuonThuInfo();

        // 6. Test thêm động vật
        System.out.println("\n-------------------- TEST THEM DONG VAT --------------------");
        if (chuong1 != null) {
            System.out.println("Test them ma con meo voi ma con vat: " + 3);
            chuong1.addMotDongVat(m1);
            chuong1.printChuongInfo();
        }

        // 6. Test xóa động vật
        System.out.println("\n-------------------- TEST XOA DONG VAT --------------------");
        if (chuong1 != null) {
            System.out.println("Test xoa ma con vat: " + 1);
            chuong1.deleteMotDongVat(1);
            chuong1.printChuongInfo();
        }

        // 7. Test thêm chuồng
        System.out.println("\n-------------------- TEST THEM CHUONG --------------------");
        System.out.println("Test them chuong: " + 103 + " && Them con vat: " + 5);
        myZoo.addChuong(103);
        Chuong chuong3 = myZoo.getChuongBangMa(103);
        if (chuong3 != null) {
            chuong3.addMotDongVat(cs1);
        }
        myZoo.printVuonThuInfo();

        // 7. Test xóa chuồng
        System.out.println("\n-------------------- TEST XOA CHUONG --------------------");
        System.out.println("Test xoa chuong: " + 102);
        myZoo.removeChuong(102);
        myZoo.printVuonThuInfo();
    }
}