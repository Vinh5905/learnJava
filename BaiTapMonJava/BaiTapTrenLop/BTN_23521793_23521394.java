public class BTN_23521793_23521394 {
    public static class Book {
        private String title;
        private String author;
        private double priceAfterDiscount;
        private double price;
        private double discount;

        Book() {
            this("Unknown", "Unknown", 0.0, 0);
        }

        Book(String title) {
            this(title, "Unknown", 0.0, 0);
        }

        Book(String title, String author) {
            this(title, author, 0.0, 0);
        }

        Book(String title, String author, double price) {
            this(title, author, price, 0);
        }

        Book(String title, String author, double price, double discount) {
            this.title = title;
            this.author = author;
            this.price = price;
            this.discount = discount;
            this.priceAfterDiscount = this.price - this.price * this.discount; 
        }

        public int getBookInRange(int range) {
            if (this.price > 0) {
                return 1;
            }
            return 0;
        }

        public double getPrice() {
            return this.price;
        }

        public double getPriceAfterDiscount() {
            return this.priceAfterDiscount;
        }

        // Getter và Setter cho Discount
        public double getDiscount() {
            return discount;
        }

        public void setDiscount(double discount) {
            if (discount >= 0) {
                this.discount = discount;
                applyDiscount();
            } else {
                System.out.println("Giảm giá không hợp lệ!");
            }
        }

        private void setNewPrice(double newPrice) {
            if (newPrice > 0) {
                this.priceAfterDiscount = newPrice;
            }
        }

        public void applyDiscount() {
            double newPrice = this.price - this.price * this.discount;
            setNewPrice(newPrice);
        }

        public void printInfo() {
            System.out.printf("Book[title=%s, author=%s, price=%.1f]%n", this.title, this.author, this.price);
        }

        public void printInfoAfterDiscount() {
            System.out.printf("Book[title=%s, author=%s, price=%.1f]%n", this.title, this.author,
                    this.priceAfterDiscount);
        }
    }

    public static void main(String[] args) {
        int n = 5;
        Book[] books = new Book[n];

        books[0] = new Book("Clean Code", "Robert Martin", 450000.0, 0.1);
        books[1] = new Book("Java Basics");
        books[2] = new Book("Doraemon", "Fujiko Fujio", 30000.0, 0.1);
        books[3] = new Book("Clean Code", "Robert Martin", 450000.0);
        books[4] = new Book();

        System.out.println("\n=== DANH SACH SACH BAN DAU ===");
        for (Book b : books) {
            b.printInfo();
        }

        System.out.println("\n=== DANH SACH SACH SAU KHI CAP NHAT GIAM GIA ===");
        for (Book b : books) {
            b.printInfoAfterDiscount();
        }

        // --- PHẦN THỐNG KÊ ---
        int countGreaterThanZero = 0;
        double totalSum = 0;
        Book maxPriceBook = books[0];

        for (Book b : books) {
            if (b.getBookInRange(0) == 1) {
                countGreaterThanZero++;
            }

            totalSum += b.getPrice();

            if (b.getPrice() > maxPriceBook.getPrice()) {
                maxPriceBook = b;
            }
        }

        double averagePrice = totalSum / n;

        // --- IN KẾT QUẢ ---
        System.out.println("\n=== THONG KE ===");
        System.out.println("So sach co gia > 0: " + countGreaterThanZero);
        System.out.printf("Tong gia tat ca sach: %.1f%n", totalSum);
        System.out.printf("Gia trung binh: %.1f%n", averagePrice);
        System.out.println("Sach co gia cao nhat:");
        maxPriceBook.printInfo();

        System.out.println("\nCac sach co gia lon hon gia trung binh:");

        for (Book b : books) {            
            if (b.getPriceAfterDiscount() > averagePrice) {
                if (b.getDiscount() > 0) {
                    b.printInfoAfterDiscount();
                } else {
                    b.printInfo();
                }
            }
        }
    }
}
