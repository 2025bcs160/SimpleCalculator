import javax.swing.*;

public class Calculator {

    public static void main(String[] args) {

        JFrame frame = new JFrame("Simple Calculator");

        frame.setLayout(new java.awt.BorderLayout());
        JTextField display = new JTextField();
        display.setEditable(false);
        display.setHorizontalAlignment(JTextField.RIGHT);
        
        final double[] num1 = {0};
        final double[] num2 = {0};
        final String[] operator = {""};



        frame.add(display, java.awt.BorderLayout.NORTH);
        JPanel panel = new JPanel();
        panel.setLayout(new java.awt.GridLayout(5, 4));

        JButton btnClear = new JButton("C");
        panel.add(btnClear);
        JButton btnDelete = new JButton("⌫");
        panel.add(btnDelete);
        btnDelete.addActionListener(e -> {
        String text = display.getText();
        if (!text.isEmpty()) {
            display.setText(text.substring(0, text.length() - 1));
            }
       });

        btnClear.addActionListener(e -> {
            display.setText("");
            num1[0] = 0;
            num2[0] = 0;
            operator[0] = "";
    });



        JButton btn7 = new JButton("7");
        panel.add(btn7);
        btn7.addActionListener(e -> {
        display.setText(display.getText() + "7");
        });


        JButton btn8 = new JButton("8");
        panel.add(btn8);
        btn8.addActionListener(e -> {
            display.setText(display.getText() + "8");
        });


        JButton btn9 = new JButton("9");
        panel.add(btn9);
        btn9.addActionListener(e -> {
            display.setText(display.getText() + "9");
        });


        JButton btnDivide = new JButton("/");
        panel.add(btnDivide);
        btnDivide.addActionListener(e -> {
        if (!display.getText().isEmpty()) {
            num1[0] = Double.parseDouble(display.getText());
            operator[0] = "/";
            display.setText("");
        }
    });

    
        

        JButton btn4 = new JButton("4");
        panel.add(btn4);
        btn4.addActionListener(e -> {
            display.setText(display.getText() + "4");
        });


        JButton btn5 = new JButton("5");
        panel.add(btn5);
        btn5.addActionListener(e -> {
            display.setText(display.getText() + "5");
        });


        JButton btn6 = new JButton("6");
        panel.add(btn6);
        btn6.addActionListener(e -> {
            display.setText(display.getText() + "6");
        });



        JButton btnMultiply = new JButton("*");
        panel.add(btnMultiply);
        btnMultiply.addActionListener(e -> {
        if (!display.getText().isEmpty()) {
            num1[0] = Double.parseDouble(display.getText());
            operator[0] = "*";
            display.setText("");
        }
    });
        



        JButton btn1 = new JButton("1");
        panel.add(btn1);
        btn1.addActionListener(e -> {
            display.setText(display.getText() + "1");
        });


        JButton btn2 = new JButton("2");
        panel.add(btn2);
        btn2.addActionListener(e -> {
            display.setText(display.getText() + "2");
        });


        JButton btn3 = new JButton("3");
        panel.add(btn3);
        btn3.addActionListener(e -> {
            display.setText(display.getText() + "3");
        });


        JButton btnSubtract = new JButton("-");
        panel.add(btnSubtract);
        btnSubtract.addActionListener(e -> {
        if (!display.getText().isEmpty()) {
        num1[0] = Double.parseDouble(display.getText());
        operator[0] = "-";
        display.setText("");
        }
    });
        



        JButton btn0 = new JButton("0");
        panel.add(btn0);
        btn0.addActionListener(e -> {
            display.setText(display.getText() + "0");
        });


        JButton btnDecimal = new JButton(".");
        panel.add(btnDecimal);
        btnDecimal.addActionListener(e -> {
            display.setText(display.getText() + ".");
        });

        JButton btnEquals = new JButton("=");
        panel.add(btnEquals);
        JButton btnAdd = new JButton("+");
        panel.add(btnAdd);
        btnAdd.addActionListener(e -> {
        if (!display.getText().isEmpty()) {
            num1[0] = Double.parseDouble(display.getText());
            operator[0] = "+";
            display.setText("");
           }
        });

        btnEquals.addActionListener(e -> {
        if (!display.getText().isEmpty() && !operator[0].isEmpty()) {

            num2[0] = Double.parseDouble(display.getText());
            double result = 0;

            if (operator[0].equals("+")) {
                result = num1[0] + num2[0];
            } else if (operator[0].equals("-")) {
                result = num1[0] - num2[0];
            } else if (operator[0].equals("*")) {
                result = num1[0] * num2[0];
            } else if (operator[0].equals("/")) {
                result = num1[0] / num2[0];
            }

        display.setText(String.valueOf(result));
        num1[0] = result;

        // 🔥 reset for next calculation
        operator[0] = "";
    }
});
        
    
    
        

        frame.add(panel, java.awt.BorderLayout.CENTER);

        frame.setSize(300, 400);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        frame.setVisible(true);
    }
}