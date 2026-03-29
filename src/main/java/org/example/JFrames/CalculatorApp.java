package org.example.JFrames;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import java.awt.Toolkit;
import javax.swing.JTextField;
import javax.swing.JButton;
import java.awt.Font;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.ImageIcon;
import javax.swing.SwingConstants;

public class CalculatorApp extends JFrame {

    private static final long serialVersionUID = 1L;
    private JPanel contentPane;
    private JTextField textField;

    double first;
    double second;
    double result;
    String operation;
    String answer;

    /**
     * Launch the application.
     */
    public static void main(String[] args) {
        EventQueue.invokeLater(new Runnable() {
            public void run() {
                try {
                    CalculatorApp frame = new CalculatorApp();
                    frame.setVisible(true);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }

    /**
     * Create the frame.
     */
    public CalculatorApp() {
        setIconImage(Toolkit.getDefaultToolkit().getImage("C:\\Users\\anupa\\Downloads\\icons8-calculator-100 (1).png"));
        setTitle("Caculator");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 390, 484);
        contentPane = new JPanel();
        contentPane.setToolTipText("");
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        setContentPane(contentPane);
        contentPane.setLayout(null);

        textField = new JTextField();
        textField.setHorizontalAlignment(SwingConstants.RIGHT);
        textField.setFont(new Font("Tahoma", Font.PLAIN, 30));
        textField.setBounds(12, 0, 350, 81);
        contentPane.add(textField);
        textField.setColumns(10);

        JButton btnAllClear = new JButton("AC");
        btnAllClear.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                textField.setText(null);
            }
        });
        btnAllClear.setFont(new Font("Tahoma", Font.PLAIN, 20));
        btnAllClear.setBounds(12, 94, 83, 54);
        btnAllClear.setFocusable(false);
        contentPane.add(btnAllClear);

        JButton btnBackSpace = new JButton("");
        btnBackSpace.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String backSpace = null;
                if(textField.getText().length()>0) {
                    StringBuilder str = new StringBuilder(textField.getText());
                    str.deleteCharAt(textField.getText().length()-1);
                    backSpace=str.toString();
                    textField.setText(backSpace);
                }
            }
        });
        btnBackSpace.setIcon(new ImageIcon("C:\\Users\\anupa\\Downloads\\icons8-clear-30.png"));
        btnBackSpace.setFont(new Font("Tahoma", Font.PLAIN, 20));
        btnBackSpace.setBounds(100, 94, 83, 54);
        btnBackSpace.setFocusable(false);
        contentPane.add(btnBackSpace);

        JButton btnPercent = new JButton("");
        btnPercent.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                first = Double.parseDouble(textField.getText());
                textField.setText("");
                operation="%";
            }
        });
        btnPercent.setIcon(new ImageIcon("C:\\Users\\anupa\\Downloads\\icons8-percentage-30.png"));
        btnPercent.setFont(new Font("Tahoma", Font.PLAIN, 20));
        btnPercent.setBounds(191, 94, 83, 54);
        btnPercent.setFocusable(false);
        contentPane.add(btnPercent);

        JButton btnDivide = new JButton("");
        btnDivide.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                first = Double.parseDouble(textField.getText());
                textField.setText("");
                operation="/";
            }
        });
        btnDivide.setIcon(new ImageIcon("C:\\Users\\anupa\\Downloads\\icons8-divide-30.png"));
        btnDivide.setBounds(279, 94, 83, 54);
        btnDivide.setFocusable(false);
        contentPane.add(btnDivide);

        JButton btn7 = new JButton("7");
        btn7.setFont(new Font("Tahoma", Font.PLAIN, 20));
        btn7.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String number = textField.getText()+btn7.getText();
                textField.setText(number);
            }
        });
        btn7.setBounds(12, 161, 83, 54);
        btn7.setFocusable(false);
        contentPane.add(btn7);

        JButton btn8 = new JButton("8");
        btn8.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String number = textField.getText()+btn8.getText();
                textField.setText(number);
            }
        });
        btn8.setFont(new Font("Tahoma", Font.PLAIN, 20));
        btn8.setBounds(100, 161, 83, 54);
        btn8.setFocusable(false);
        contentPane.add(btn8);

        JButton btn9 = new JButton("9");
        btn9.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String number = textField.getText()+btn9.getText();
                textField.setText(number);
            }
        });
        btn9.setFont(new Font("Tahoma", Font.PLAIN, 20));
        btn9.setBounds(191, 161, 83, 54);
        btn9.setFocusable(false);
        contentPane.add(btn9);

        JButton btnMul = new JButton("");
        btnMul.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                first = Double.parseDouble(textField.getText());
                textField.setText("");
                operation="*";
            }
        });
        btnMul.setIcon(new ImageIcon("C:\\Users\\anupa\\Downloads\\icons8-multiply-30.png"));
        btnMul.setBounds(279, 161, 83, 54);
        btnMul.setFocusable(false);
        contentPane.add(btnMul);

        JButton btnSub = new JButton("");
        btnSub.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                first = Double.parseDouble(textField.getText());
                textField.setText("");
                operation="-";
            }
        });
        btnSub.setIcon(new ImageIcon("C:\\Users\\anupa\\Downloads\\icons8-subtract-30.png"));
        btnSub.setBounds(279, 228, 83, 54);
        btnSub.setFocusable(false);
        contentPane.add(btnSub);

        JButton btnAdd = new JButton("");
        btnAdd.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                first = Double.parseDouble(textField.getText());
                textField.setText("");
                operation="+";
            }
        });
        btnAdd.setIcon(new ImageIcon("C:\\Users\\anupa\\Downloads\\icons8-plus-math-30.png"));
        btnAdd.setBounds(279, 295, 83, 54);
        btnAdd.setFocusable(false);
        contentPane.add(btnAdd);

        JButton btn00 = new JButton("00");
        btn00.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String number = textField.getText()+btn00.getText();
                textField.setText(number);
            }
        });
        btn00.setFont(new Font("Tahoma", Font.PLAIN, 20));
        btn00.setBounds(12, 362, 83, 54);
        btn00.setFocusable(false);
        contentPane.add(btn00);

        JButton btn0 = new JButton("0");
        btn0.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String number = textField.getText()+btn0.getText();
                textField.setText(number);
            }
        });
        btn0.setFont(new Font("Tahoma", Font.PLAIN, 20));
        btn0.setBounds(100, 362, 83, 54);
        btn0.setFocusable(false);
        contentPane.add(btn0);

        JButton btnDot = new JButton(".");
        btnDot.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String number = textField.getText()+btnDot.getText();
                textField.setText(number);
            }
        });
        btnDot.setFont(new Font("Tahoma", Font.PLAIN, 20));
        btnDot.setBounds(191, 362, 83, 54);
        btnDot.setFocusable(false);
        contentPane.add(btnDot);

        JButton btnEqual = new JButton("");
        btnEqual.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    second = Double.parseDouble(textField.getText());

                    switch (operation) {
                        case "+":
                            result = first + second;
                            break;
                        case "-":
                            result = first - second;
                            break;
                        case "*":
                            result = first * second;
                            break;
                        case "/":
                            if (second == 0) {
                                textField.setText("Error");
                                return;
                            } else {
                                result = first / second;
                            }
                            break;
                        case "%":
                            result = first % second;
                            break;
                        default:
                            textField.setText("Invalid Operation");
                            return;
                    }

                    if (result == (long) result) {
                        textField.setText(String.format("%d", (long) result));
                    } else {
                        textField.setText(String.format("%.2f", result));
                    }



                } catch (NumberFormatException ex) {
                    textField.setText("Error");
                }
            }
        });
        btnEqual.setIcon(new ImageIcon("C:\\Users\\anupa\\Downloads\\icons8-equal-sign-30.png"));
        btnEqual.setBounds(279, 362, 83, 54);
        btnEqual.setFocusable(false);
        contentPane.add(btnEqual);

        JButton btn1 = new JButton("1");
        btn1.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String number = textField.getText()+btn1.getText();
                textField.setText(number);
            }
        });
        btn1.setFont(new Font("Tahoma", Font.PLAIN, 20));
        btn1.setBounds(12, 295, 83, 54);
        btn1.setFocusable(false);
        contentPane.add(btn1);

        JButton btn2 = new JButton("2");
        btn2.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String number = textField.getText()+btn2.getText();
                textField.setText(number);
            }
        });
        btn2.setFont(new Font("Tahoma", Font.PLAIN, 20));
        btn2.setBounds(100, 295, 83, 54);
        btn2.setFocusable(false);
        contentPane.add(btn2);

        JButton btn3 = new JButton("3");
        btn3.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String number = textField.getText()+btn3.getText();
                textField.setText(number);
            }
        });
        btn3.setFont(new Font("Tahoma", Font.PLAIN, 20));
        btn3.setBounds(191, 295, 83, 54);
        btn3.setFocusable(false);
        contentPane.add(btn3);

        JButton btn4 = new JButton("4");
        btn4.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String number = textField.getText()+btn4.getText();
                textField.setText(number);
            }
        });
        btn4.setFont(new Font("Tahoma", Font.PLAIN, 20));
        btn4.setBounds(12, 228, 83, 54);
        btn4.setFocusable(false);
        contentPane.add(btn4);

        JButton btn5 = new JButton("5");
        btn5.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String number = textField.getText()+btn5.getText();
                textField.setText(number);
            }
        });
        btn5.setFont(new Font("Tahoma", Font.PLAIN, 20));
        btn5.setBounds(100, 228, 83, 54);
        btn5.setFocusable(false);
        contentPane.add(btn5);

        JButton btn6 = new JButton("6");
        btn6.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String number = textField.getText()+btn6.getText();
                textField.setText(number);
            }
        });
        btn6.setFont(new Font("Tahoma", Font.PLAIN, 20));
        btn6.setBounds(191, 228, 83, 54);
        btn6.setFocusable(false);
        contentPane.add(btn6);

    }
}

