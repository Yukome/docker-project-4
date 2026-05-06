import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Calculator extends JFrame implements ActionListener {
    private JTextField display;
    private double num1=0, num2=0, result=0;
    private char op;
    private boolean startNew=true;

    public Calculator() {
        setTitle("Docker Calculator");
        setSize(300,400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        display = new JTextField();
        display.setFont(new Font("Arial", Font.BOLD, 24));
        display.setEditable(false);
        display.setHorizontalAlignment(JTextField.RIGHT);
        add(display, BorderLayout.NORTH);

        JPanel panel = new JPanel(new GridLayout(4,4));
        String[] btns = {"7","8","9","/","4","5","6","*","1","2","3","-","0","C","=","+"};
        for(String text: btns) {
            JButton btn = new JButton(text);
            btn.addActionListener(this);
            panel.add(btn);
        }
        add(panel, BorderLayout.CENTER);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        String cmd = e.getActionCommand();
        if(cmd.charAt(0) >= '0' && cmd.charAt(0) <= '9') {
            if(startNew) {
                display.setText(cmd);
                startNew=false;
            } else {
                display.setText(display.getText()+cmd);
            }
        } else if(cmd.equals("C")) {
            display.setText("");
            startNew=true;
        } else if(cmd.equals("=")) {
            num2 = Double.parseDouble(display.getText());
            compute();
            display.setText(String.valueOf(result));
            startNew=true;
        } else {
            num1 = Double.parseDouble(display.getText());
            op = cmd.charAt(0);
            display.setText("");
            startNew=true;
        }
    }

    private void compute() {
        switch(op) {
            case '+': result = num1+num2; break;
            case '-': result = num1-num2; break;
            case '*': result = num1*num2; break;
            case '/': result = num2!=0 ? num1/num2 : 0; break;
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Calculator());
    }
}