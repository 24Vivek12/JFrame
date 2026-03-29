package org.example.JFrames;

import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.awt.event.*;

public class MyCalculator {
    private JFrame frame;
    private JTextField display;
    private String operator = "";
    private int num1 = 0;
    private boolean startNewNumber = true;

    public MyCalculator() {
        frame = new JFrame("GUI-Calculator");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(350, 500);
        frame.setLayout(new BorderLayout(5, 5));
        frame.getContentPane().setBackground(new Color(45, 45, 48));

        // Display Panel Field

        display = new JTextField("0");
        display.setEditable(false);
        display.setFont(new Font("Times New Roman", Font.BOLD, 48));
        display.setHorizontalAlignment(JTextField.RIGHT);
        display.setBackground(new Color(30, 30, 30));
        display.setForeground(new Color(0, 255, 150));
        display.setBorder(new LineBorder(new Color(0, 200, 120), 3));
        display.setCaretColor(new Color(0, 255, 150));
        frame.add(display, BorderLayout.NORTH);

        // Panel for buttons

        JPanel panel = new JPanel(new GridLayout(6, 4, 5, 5));
        panel.setBackground(new Color(45, 45, 48));
        String[] buttons = {
                "%", "C", "÷","X",
                "7", "8", "9", "×",
                "4", "5", "6", "−",
                "1", "2", "3", "+",
                "±", "0", ".", "="
        };

        for (String text : buttons) {
            JButton button = new JButton(text);
            button.setFont(new Font("Times New Roman", Font.BOLD, 20));
            button.setFocusPainted(false);
            button.setBorder(new LineBorder(new Color(100, 100, 100), 1));
            
            // Operator buttons (orange)
            if (text.matches("[+−×÷%=]")) {
                button.setBackground(new Color(255, 140, 0));
                button.setForeground(new Color(255, 255, 255));
            }
            // Clear/Delete buttons (red)
            else if (text.equals("C") || text.equals("X")) {
                button.setBackground(new Color(220, 53, 69));
                button.setForeground(new Color(255, 255, 255));
            }
            // Special buttons (purple)
            else if (text.equals("±")) {
                button.setBackground(new Color(111, 66, 193));
                button.setForeground(new Color(255, 255, 255));
            }
            // Number buttons (dark gray)
            else {
                button.setBackground(new Color(60, 60, 60));
                button.setForeground(new Color(0, 255, 150));
            }
            
            button.setOpaque(true);
            panel.add(button);

            // Action listener (basic handlers only)
            button.addActionListener(e -> handleButton(text));
        }

        frame.add(panel, BorderLayout.CENTER);
        frame.setVisible(true);
    }

    private void handleButton(String text) {
        if (text.matches("[0-9]")) {
            if (startNewNumber || display.getText().equals("0")) {
                display.setText(text);
            } else {
                display.setText(display.getText() + text);
            }
            startNewNumber = false;
        } else if (text.equals(".")) {
            if (!display.getText().contains(".")) {
                display.setText(display.getText() + ".");
            }
        } else if (text.matches("[+−×÷]")) {
            operator = text;
            num1 = Integer.parseInt(display.getText());
            startNewNumber = true;
        } else if (text.equals("=")) {
            int num2 = Integer.parseInt(display.getText());
            int result = switch (operator) {
                case "+" -> num1 + num2;
                case "−" -> num1 - num2;
                case "×" -> num1 * num2;
                case "÷" -> num2 != 0 ? num1 / num2 : 0;
                default -> num2;
            };
            display.setText(String.valueOf(result));
            startNewNumber = true;
        } else if (text.equals("C") || text.equals("CE")) {
            display.setText("0");
            num1 = 0;
            operator = "";
            startNewNumber = true;
        } else if (text.equals("X")) {
            String current = display.getText();
            if (current.length() > 1)
                display.setText(current.substring(0, current.length() - 1));
            else
                display.setText("0");
        } else if (text.equals("±")) {
            int val = Integer.parseInt(display.getText());
            display.setText(String.valueOf(-val));
        } else if (text.equals("1/x")) {
            int val = Integer.parseInt(display.getText());
            display.setText(val != 0 ? String.valueOf(1 / val) : "0");
        } else if (text.equals("x²")) {
            int val = Integer.parseInt(display.getText());
            display.setText(String.valueOf(val * val));
        } else if (text.equals("√")) {
            int val = Integer.parseInt(display.getText());
            display.setText(val >= 0 ? String.valueOf(Math.sqrt(val)) : "0");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(MyCalculator::new);
    }
}

