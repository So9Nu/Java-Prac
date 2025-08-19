import javax.swing.*;
import java.awt.event.*;
import java.io.ObjectInputFilter;

public class FactorialCubeGUI {
    public static void main(String[] args) {
//        JFrame frame = new JFrame("Factorial and Cube Finder");
//        frame.setSize(400, 300);
//        frame.setLayout(null);
//        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        JFrame frame=new JFrame("Factorial and cube");
        frame.setSize(400,300);
        frame.setLayout(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);

        // Label
//        JLabel label = new JLabel("Enter a number:");
//        label.setBounds(30, 30, 120, 30);
//        frame.add(label);
//
//        // Text Field
//        JTextField inputField = new JTextField();
//        inputField.setBounds(150, 30, 100, 30);
//        frame.add(inputField);
//
//        // Result Label
//        JLabel resultLabel = new JLabel("Result: ");
//        resultLabel.setBounds(30, 160, 300, 30);
//        frame.add(resultLabel);
//
//        // Factorial Button
//        JButton factButton = new JButton("Factorial");
//        factButton.setBounds(30, 80, 100, 30);
//        frame.add(factButton);
//
//        // Cube Button
//        JButton cubeButton = new JButton("Cube");
//        cubeButton.setBounds(150, 80, 100, 30);
//        frame.add(cubeButton);
        JLabel label=new JLabel("enter a number");
        label.setBounds(30,30,120,30);
        frame.add(label);

        JTextField inputField=new JTextField();
        inputField.setBounds(150,30,100,30);
        frame.add(inputField);

        JLabel resultLabel=new JLabel("Result :");
        resultLabel.setBounds(30,160,300,30);
        frame.add(resultLabel);

        JButton factButton=new JButton("Factorial");
        factButton.setBounds(30,80,100,30);
        frame.add(factButton);

        JButton cubeButton=new JButton("Cube");
        cubeButton.setBounds(150,80,100,30);
        frame.add(cubeButton);

        factButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try{
                    int num=Integer.parseInt(inputField.getText());
                    long fact=1;
                    for(int i=1;i<=num;i++){
                        fact*=i;
                    }
                    resultLabel.setText("Factorial of "+num+"is:"+fact);
                }catch (NumberFormatException ex){
                    resultLabel.setText("please enter a valid number");
                }

            }
        });


        // Factorial Logic
//        factButton.addActionListener(new ActionListener() {
//            public void actionPerformed(ActionEvent e) {
//                try {
//                    int num = Integer.parseInt(inputField.getText());
//                    long fact = 1;
//                    for (int i = 1; i <= num; i++) {
//                        fact *= i;
//                    }
//                    resultLabel.setText("Factorial of " + num + " is: " + fact);
//                } catch (NumberFormatException ex) {
//                    resultLabel.setText("Please enter a valid number!");
//                }
//            }
//        });

        // Cube Logic
        cubeButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try{
                    int num =Integer.parseInt(inputField.getText());
                    int cube = num*num*num;
                    resultLabel.setText("cube of "+num+"is:"+cube);
                }catch (NumberFormatException ex){
                    resultLabel.setText("please enter a valid number!");
                }
            }
        });
//        cubeButton.addActionListener(new ActionListener() {
//            public void actionPerformed(ActionEvent e) {
//                try {
//                    int num = Integer.parseInt(inputField.getText());
//                    int cube = num * num * num;
//                    resultLabel.setText("Cube of " + num + " is: " + cube);
//                } catch (NumberFormatException ex) {
//                    resultLabel.setText("Please enter a valid number!");
//                }
//            }
//        });
//
//        frame.setVisible(true);
    }
}