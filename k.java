import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class k implements ActionListener {
    JFrame frame;
    JTextField display;
    StringBuilder input = new StringBuilder();
    double num1 = 0, num2 = 0;
    char operator;

    public void k() {
        frame = new JFrame("Calculator");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(350, 450);
        frame.setLayout(new BorderLayout());

        // 显示区域
        display = new JTextField();
        display.setHorizontalAlignment(SwingConstants.RIGHT);
        display.setFont(new Font("Arial", Font.PLAIN, 40));
        display.setEditable(false);
        frame.add(display, BorderLayout.NORTH);

        // 按钮面板
        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(5, 4, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // 按钮数组
        String[] buttons = {
                "7", "8", "9", "/",
                "4", "5", "6", "*",
                "1", "2", "3", "-",
                "0", ".", "=", "+",
                "CLR"
        };

        for (String text : buttons) {
            JButton btn = new JButton(text);
            btn.setFont(new Font("Arial", Font.PLAIN, 24));
            btn.addActionListener(this);
            panel.add(btn);
        }

        frame.add(panel, BorderLayout.CENTER);
        frame.setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String command = e.getActionCommand();

        if (command.charAt(0) == 'C') {
            input.setLength(0);
            display.setText("");
            num1 = num2 = 0;
        } else if (command.charAt(0) == '=') {
            num2 = Double.parseDouble(input.toString());
            double result = 0;
            switch (operator) {
                case '+': result = num1 + num2; break;
                case '-': result = num1 - num2; break;
                case '*': result = num1 * num2; break;
                case '/': result = num1 / num2; break;
            }
            display.setText(String.valueOf(result));
            input.setLength(0);
        } else if ("+-*/".contains(command)) {
            num1 = Double.parseDouble(input.toString());
            operator = command.charAt(0);
            input.setLength(0);
        } else {
            input.append(command);
            display.setText(input.toString());
        }
    }

    public static void main(String[] args) {
        new k();
    }
}