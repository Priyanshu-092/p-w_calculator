import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.border.LineBorder;

public class java {

    JFrame frame = new JFrame("Price-Weight Calculator");
    JLabel display = new JLabel("0");

    JPanel displayPanel = new JPanel();
    JPanel buttonPanel = new JPanel();

    String firstValue = "";
    String secondValue = "";
    String thirdValue = "";

    int step = 0; // track input step khnkjkjknkbkj
    String mode = ""; // QTY or PRICE

    Color black = new Color(28, 28, 28);
    Color blue = new Color(59, 130, 246);
    Color green = new Color(34, 197, 94);
    Color orange = new Color(255, 150, 1);

    String[] buttons = {
    "AC", "QTY", "PRICE", "=",
    "7", "8", "9", "4",
    "5", "6", "3", "2",
    "1", "0", ".", ","
};



    java() {

        frame.setSize(360, 540);
        frame.setLayout(new BorderLayout());
        frame.setResizable(false);
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        display.setFont(new Font("Arial", Font.BOLD, 32));
        display.setForeground(Color.WHITE);
        display.setBackground(black);
        display.setHorizontalAlignment(JLabel.RIGHT);
        display.setOpaque(true);

        displayPanel.setLayout(new BorderLayout());
        displayPanel.add(display);
        frame.add(displayPanel, BorderLayout.NORTH);

        buttonPanel.setLayout(new GridLayout(4, 4, 6, 6));

        frame.add(buttonPanel);

        for (String text : buttons) {

            JButton btn = new JButton(text);
            btn.setFont(new Font("Arial", Font.BOLD, 20));
            btn.setFocusable(false);
            btn.setBorder(new LineBorder(black));

            if (text.equals("AC")) btn.setBackground(green);
            else if (text.equals("=")) btn.setBackground(orange);
            else if (text.equals("QTY") || text.equals("PRICE")) btn.setBackground(blue);
            else btn.setBackground(Color.DARK_GRAY);

            btn.setForeground(Color.WHITE);

            if (!text.equals("")) {
                btn.addActionListener(e -> handleButton(text));
            } else {
                btn.setEnabled(false);
            }

            buttonPanel.add(btn);
        }

        frame.setVisible(true);
    }

    void handleButton(String text) {

        if (text.equals("AC")) {
            reset();
            return;
        }

        if (text.equals("QTY") || text.equals("PRICE")) {
            mode = text;
            step = 1;
            display.setText("Enter Given Money");
            return;
        }

        if (text.equals("=")) {
            calculate();
            return;
        }

        // Number input
        if (step >= 1) {
            if (display.getText().matches("[A-Za-z ]+")) {
                display.setText(text);
            } else {
                display.setText(display.getText().equals("0") ? text : display.getText() + text);
            }
        }
    }

    void calculate() {
        try {
            String[] values = display.getText().split(",");
            double a = Double.parseDouble(values[0]);
            double b = Double.parseDouble(values[1]);
            double c = Double.parseDouble(values[2]);

            double result;

            if (mode.equals("QTY")) {
                result = (a * b) / c;
                display.setText("Quantity: " + (int) result + " g");
            } else {
                result = (a * b) / c;
                display.setText("Price: ₹" + (int) result);
            }

        } catch (Exception e) {
            display.setText("Error");
        }
    }

    void reset() {
        display.setText("0");
        step = 0;
        mode = "";
    }

    public static void main(String[] args) {
        new java();
    }
}
 
// How To Use (User Flow)
// Quantity Mode

// Click QTY

// Enter:

// Given Money

// Original Quantity

// Original Price
// (comma separated → 100,500,200)

// Press =

// Result → grams

// Price Mode

// Click PRICE

// Enter:

// New Quantity

// Original Price

// Original Quantity

// Press =

// Result → ₹ price