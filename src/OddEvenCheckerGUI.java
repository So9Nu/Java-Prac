import javax.swing.*;
import java.awt.event.*;

public class OddEvenCheckerGUI {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Odd Even Checker");
        frame.setSize(400, 250);
        frame.setLayout(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Label
//        JLabel label = new JLabel("Enter a number:");
//        label.setBounds(30, 30, 120, 30);
//        frame.add(label);
//
//        // Text Field
//        JTextField numberField = new JTextField();
//        numberField.setBounds(150, 30, 100, 30);
//        frame.add(numberField);
//
//        // Button
//        JButton checkBtn = new JButton("Check");
//        checkBtn.setBounds(150, 80, 100, 30);
//        frame.add(checkBtn);
//
//        // Result Label
//        JLabel resultLabel = new JLabel("Result: ");
//        resultLabel.setBounds(30, 130, 300, 30);
//        frame.add(resultLabel);
        JLabel label=new JLabel("enter a number");
        label.setBounds(30,30,120,30);
        frame.add(label);

        JTextField numberField=new JTextField();
        numberField.setBounds(150,30,100,30);
        frame.add(numberField);

        JButton checkBtn=new JButton("Check");
        checkBtn.setBounds(150,80,100,30);
        frame.add(checkBtn);

        JLabel resulLabel=new JLabel("Result");
        resulLabel.setBounds(30,130,300,30);
        frame.add(resulLabel);


        // Button action
//        checkBtn.addActionListener(new ActionListener() {
//            public void actionPerformed(ActionEvent e) {
//                try {
//                    int num = Integer.parseInt(numberField.getText());
//                    if (num % 2 == 0) {
//                        resultLabel.setText("Result: " + num + " is Even");
//                    } else {
//                        resultLabel.setText("Result: " + num + " is Odd");
//                    }
//                } catch (NumberFormatException ex) {
//                    resultLabel.setText("Please enter a valid number!");
//                }
//            }
//        });
        checkBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try{
                    int num=Integer.parseInt(numberField.getText());
                    if(num%2==0){
                        resulLabel.setText("Result :"+num+"is even");

                    }else{
                        resulLabel.setText("Result :"+num+"is odd");
                    }
                } catch (NumberFormatException ex){
                    resulLabel.setText("please enter a valid number");
                }
            }
        });

        frame.setVisible(true);
    }
}