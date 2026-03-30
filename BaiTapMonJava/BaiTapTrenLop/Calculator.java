import java.awt.*;
import java.awt.event.*;

public class Calculator extends Frame implements ActionListener {
    // Các thành phần giao diện
    private TextField display;
    private Button[] numberButtons = new Button[10];
    private Button btnAdd, btnSub, btnMul, btnDiv, btnEqual, btnDot, btnAC, btnDel;

    // Biến logic
    private double num1 = 0, num2 = 0, result = 0;
    private char operator;

    public Calculator() {
        // Thiết lập Frame
        setTitle("Calculator");
        setSize(300, 450);
        setLayout(new BorderLayout(10, 10));
        setBackground(new Color(230, 230, 230));

        // 1. Màn hình hiển thị (ô text đáp án)
        display = new TextField("0");
        display.setEditable(false);
        display.setFont(new Font("Arial", Font.PLAIN, 30));
        display.setBackground(Color.WHITE);
        add(display, BorderLayout.NORTH);

        // 2. Panel chứa các nút bấm dùng GridBagLayout để tùy biến kích thước nút
        Panel buttonPanel = new Panel();
        buttonPanel.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.BOTH;
        gbc.insets = new Insets(5, 5, 5, 5); // Khoảng cách giữa các nút
        gbc.weightx = 1.0;
        gbc.weighty = 1.0;

        // Khởi tạo các nút chức năng
        btnAC = new Button("AC");
        btnDiv = new Button("/");
        btnMul = new Button("*");
        btnSub = new Button("-");
        btnAdd = new Button("+");
        btnEqual = new Button("=");
        btnDot = new Button(".");
        btnDel = new Button("Del");

        for (int i = 0; i < 10; i++) {
            numberButtons[i] = new Button(String.valueOf(i));
            numberButtons[i].addActionListener(this);
        }

        // Gán sự kiện cho các nút chức năng
        Button[] opButtons = {btnAC, btnDiv, btnMul, btnSub, btnAdd, btnEqual, btnDot, btnDel};
        for (Button b : opButtons) b.addActionListener(this);

        // --- Hàng 1 ---
        addComponent(buttonPanel, btnAC, 0, 0, 1, 1, gbc);
        addComponent(buttonPanel, btnDiv, 1, 0, 1, 1, gbc);
        addComponent(buttonPanel, btnMul, 2, 0, 1, 1, gbc);
        addComponent(buttonPanel, btnSub, 3, 0, 1, 1, gbc);

        // --- Hàng 2 ---
        addComponent(buttonPanel, numberButtons[7], 0, 1, 1, 1, gbc);
        addComponent(buttonPanel, numberButtons[8], 1, 1, 1, 1, gbc);
        addComponent(buttonPanel, numberButtons[9], 2, 1, 1, 1, gbc);
        // Nút cộng (+) chiếm 2 hàng
        addComponent(buttonPanel, btnAdd, 3, 1, 1, 2, gbc);

        // --- Hàng 3 ---
        addComponent(buttonPanel, numberButtons[4], 0, 2, 1, 1, gbc);
        addComponent(buttonPanel, numberButtons[5], 1, 2, 1, 1, gbc);
        addComponent(buttonPanel, numberButtons[6], 2, 2, 1, 1, gbc);

        // --- Hàng 4 ---
        addComponent(buttonPanel, numberButtons[1], 0, 3, 1, 1, gbc);
        addComponent(buttonPanel, numberButtons[2], 1, 3, 1, 1, gbc);
        addComponent(buttonPanel, numberButtons[3], 2, 3, 1, 1, gbc);
        // Nút bằng (=) chiếm 2 hàng
        addComponent(buttonPanel, btnEqual, 3, 3, 1, 2, gbc);

        // --- Hàng 5 ---
        addComponent(buttonPanel, btnDel, 0, 4, 1, 1, gbc);
        addComponent(buttonPanel, numberButtons[0], 1, 4, 1, 1, gbc);
        addComponent(buttonPanel, btnDot, 2, 4, 1, 1, gbc);

        add(buttonPanel, BorderLayout.CENTER);

        
        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                System.exit(0);
            }
        });

        setVisible(true);
    }

    // Hàm phụ trợ để thêm component vào GridBagLayout
    private void addComponent(Container container, Component component, int x, int y, int width, int height, GridBagConstraints gbc) {
        gbc.gridx = x;
        gbc.gridy = y;
        gbc.gridwidth = width;
        gbc.gridheight = height;
        container.add(component, gbc);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        Object source = e.getSource();

        // Xử lý các nút số
        for (int i = 0; i < 10; i++) {
            if (source == numberButtons[i]) {
                if (display.getText().equals("0")) display.setText("");
                display.setText(display.getText() + i);
                return;
            }
        }

        if (source == btnDot) {
            if (!display.getText().contains(".")) display.setText(display.getText() + ".");
        } else if (source == btnAC) {
            display.setText("0");
            num1 = 0;
        } else if (source == btnDel) {
            String str = display.getText();
            if (str.length() > 0) display.setText(str.substring(0, str.length() - 1));
            if (display.getText().isEmpty()) display.setText("0");
        } else if (source == btnAdd || source == btnSub || source == btnMul || source == btnDiv) {
            num1 = Double.parseDouble(display.getText());
            operator = ((Button)source).getLabel().charAt(0);
            display.setText("");
        } else if (source == btnEqual) {
            num2 = Double.parseDouble(display.getText());
            switch (operator) {
                case '+': result = num1 + num2; break;
                case '-': result = num1 - num2; break;
                case '*': result = num1 * num2; break;
                case '/': result = num1 / num2; break;
            }
            display.setText(String.valueOf(result));
            num1 = result;
        }
    }

    public static void main(String[] args) {
        new Calculator();
    }
}