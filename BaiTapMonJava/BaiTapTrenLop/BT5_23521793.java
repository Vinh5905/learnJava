import java.util.Scanner;

public class BT5_23521793 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Value of m: ");
        int m = sc.nextInt();
        System.out.print("Value of n: ");
        int n = sc.nextInt();

        Matrix mt = new Matrix(m, n);
        mt.inputMatrix(sc);

        // Câu a
        double minEven = mt.findMinPositiveEvenElement();
        System.out.println("Min positive even: " + (minEven == Double.MAX_VALUE ? "Not found" : minEven));

        // Câu b
        System.out.println("Avg of min elements in each col: " + mt.calcAvgMinElementInEachCol());

        // Câu c
        mt.deleteRowHasMaxSum();
        System.out.println("Matrix after deleting row with max sum:");
        mt.printMatrix();

        // Câu d
        mt.checkSpecialMatrices();

        // Câu e
        Matrix mtN = new Matrix(n, m);
        System.out.println("Input Matrix N (" + n + "x" + m + "):");
        mtN.inputMatrix(sc);
        Matrix product = mt.multiplyWith(mtN);
        if (product != null) {
            System.out.println("Product of M and N:");
            product.printMatrix();
            // Câu f
            System.out.println("Transpose of product matrix:");
            product.transpose().printMatrix();
        }
    }
}

class Matrix {
    private int m, n;
    private double[][] matrix;

    public Matrix(int m, int n) {
        this.m = m;
        this.n = n;
        this.matrix = new double[m][n];
    }

    public void inputMatrix(Scanner sc) {
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                System.out.printf("Matrix[%d][%d]: ", i, j);
                matrix[i][j] = sc.nextDouble();
            }
        }
    }

    public void printMatrix() {
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print(matrix[i][j] + "\t");
            }
            System.out.println();
        }
    }

    // Câu a: Tìm phần tử chẵn dương nhỏ nhất
    public double findMinPositiveEvenElement() {
        double min = Double.MAX_VALUE;
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (matrix[i][j] > 0 && matrix[i][j] % 2 == 0 && matrix[i][j] < min) {
                    min = matrix[i][j];
                }
            }
        }
        return min;
    }

    // Câu b: Tính trung bình các phần tử nhỏ nhất trên mỗi cột
    public double calcAvgMinElementInEachCol() {
        double sumMin = 0;
        for (int j = 0; j < n; j++) {
            double min_col = matrix[0][j];
            for (int i = 1; i < m; i++) {
                if (matrix[i][j] < min_col) min_col = matrix[i][j];
            }
            sumMin += min_col;
        }
        return sumMin / n;
    }

    // Câu c: Xóa dòng có tổng lớn nhất
    public void deleteRowHasMaxSum() {
        if (m <= 0) return;
        double maxSum = -Double.MAX_VALUE;
        int indexRow = 0;
        for (int i = 0; i < m; i++) {
            double sumRow = 0;
            for (int j = 0; j < n; j++) sumRow += matrix[i][j];
            if (sumRow > maxSum) {
                maxSum = sumRow;
                indexRow = i;
            }
        }
        double[][] newMatrix = new double[m - 1][n];
        for (int i = 0, curr = 0; i < m; i++) {
            if (i == indexRow) continue;
            newMatrix[curr++] = matrix[i];
        }
        this.matrix = newMatrix;
        this.m--;
    }

    // Câu d: Kiểm tra ma trận vuông, tam giác trên/dưới
    public void checkSpecialMatrices() {
        if (m != n) {
            System.out.println("Not a square matrix.");
            return;
        }
        boolean upper = true, lower = true;
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (i > j && matrix[i][j] != 0) upper = false;
                if (i < j && matrix[i][j] != 0) lower = false;
            }
        }
        System.out.println("Square matrix: Yes");
        System.out.println("Upper triangular: " + upper);
        System.out.println("Lower triangular: " + lower);
    }

    // Câu e: Tính tích hai ma trận M và N
    public Matrix multiplyWith(Matrix other) {
        if (this.n != other.m) return null;
        Matrix res = new Matrix(this.m, other.n);
        for (int i = 0; i < this.m; i++) {
            for (int j = 0; j < other.n; j++) {
                for (int k = 0; k < this.n; k++) {
                    res.matrix[i][j] += this.matrix[i][k] * other.matrix[k][j];
                }
            }
        }
        return res;
    }

    // Câu f: Chuyển vị ma trận
    public Matrix transpose() {
        Matrix res = new Matrix(n, m);
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) res.matrix[j][i] = matrix[i][j];
        }
        return res;
    }
}