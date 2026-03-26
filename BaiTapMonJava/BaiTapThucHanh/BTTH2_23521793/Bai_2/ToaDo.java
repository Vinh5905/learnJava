package BaiTapMonJava.BaiTapThucHanh.BTTH2_23521793.Bai_2;

public class ToaDo {
    private double x, y;

    public ToaDo(double x, double y) {
        this.x = x;
        this.y = y;
    }

    public double getX() {
        return x;
    }

    public void setX(double x) {
        this.x = x;
    }

    public double getY() {
        return y;
    }

    public void setY(double y) {
        this.y = y;
    }

    public static double khoangCach2ToaDo(ToaDo A, ToaDo B) {
        double dx = A.getX() - B.getX();
        double dy = A.getY() - B.getY();
        return Math.sqrt(Math.pow(dx, 2) + Math.pow(dy, 2));
    }


}
