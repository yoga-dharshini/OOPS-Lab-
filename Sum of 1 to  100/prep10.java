package thirteen;
import java.awt.event.*;
import javax.swing.*;
public class prep10 {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Temperature Converter");
        JLabel label1 = new JLabel("YOGADHARSHINI S 2117250020514");
        JLabel label2 = new JLabel("Enter temperature:");
        JTextField text = new JTextField();
        JButton button1 = new JButton("Convert to Fahrenheit");
        JLabel result1 = new JLabel("");
        JButton button2 = new JButton("Convert to Celsius");
        JLabel result2 = new JLabel("");
        JButton button3 = new JButton("Clear");
        frame.setLayout(null);
        label1.setBounds(30, 9, 300, 30);
        label2.setBounds(50, 30, 120, 30);
        text.setBounds(180, 30, 150, 30);
        button1.setBounds(100, 80, 200, 30);
        result1.setBounds(50, 120, 300, 30);
        button2.setBounds(100, 170, 200, 30);
        result2.setBounds(50, 210, 300, 30);
        button3.setBounds(150, 250, 100, 30);
        button1.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    if (text.getText().trim().isEmpty()) {
                        result1.setText("Please enter a number");
                    }
                    else {
                        double temp = Double.parseDouble(text.getText());
                        double fahrenheit = (temp * 9 / 5) + 32;
                        result1.setText("Fahrenheit = " + fahrenheit + " F");
                        text.setText(String.valueOf(fahrenheit));
                    }
                }
                catch (NumberFormatException ex) {
                    result1.setText("Invalid input! Please enter a valid number");
                }
            }
        });
        button2.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    if (text.getText().trim().isEmpty()) {
                        result2.setText("Please enter a number");
                    }
                    else {
                        double temp = Double.parseDouble(text.getText());
                        double celsius = 5 * (temp - 32) / 9;
                        result2.setText("Celsius = " + celsius + " C");
                        text.setText(String.valueOf(celsius));
                    }
                }
                catch (NumberFormatException ex) {
                    result2.setText("Invalid input! Please enter a valid number");
                }
            }
        });
        button3.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                text.setText("");
                result1.setText("");
                result2.setText("");
            }
        });
        frame.add(label1);
        frame.add(label2);
        frame.add(text);
        frame.add(button1);
        frame.add(result1);
        frame.add(button2);
        frame.add(result2);
        frame.add(button3);
        frame.setSize(400, 350);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}
