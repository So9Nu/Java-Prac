import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.lang.reflect.Array;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class Main {
     public static void main(String[] args) {


//Apple apple=new Apple("apple","sweet");
//apple.eat();
//
//Orange orange=new Orange("orange","sour");
//orange.eat();

//          String palindrome = "racecar";
//          char[] p=palindrome.toCharArray();
//
//          String result="";
//
//          for(int i=p.length-1;i>=0;i--)
//          {
//               result+=p[i];
//
//          }
//
//          if(result)
////
//          String url = "jdbc:mysql://localhost/company";
//          String user = "root";
//          String password = "";
//          try {
//               Class.forName("com.mysql.cj.jdbc.Driver");
//     Connection con = DriverManager.getConnection(url,user,password);
//               PreparedStatement pst= con.prepareStatement("insert into Employee (id,name,age)value(?,?,?)");
//               pst.setInt(1,201);
//               pst.setString(2,"sonu");
//               pst.setInt(3,22);
//               pst.executeUpdate();
//               pst.close();
//               con.close();
//          } catch (ClassNotFoundException e) {
//               throw new RuntimeException(e);
//          } catch (SQLException e) {
//              throw new RuntimeException(e);
//          }


//          JFrame frame= new JFrame("square");
//          frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
//          frame.setSize(500,500);
//          frame.setVisible(true);
          JFrame frame = new JFrame();
          frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
          frame.setSize(500,500);
          frame.setVisible(true);


//          JLabel label=new JLabel("Enter a number");
//          label.setBounds(30, 30, 120, 30);
          JLabel label=new JLabel("enter a number");
          label.setBounds(30,30,100,30);
          frame.add(label);


//          JTextField textField=new JTextField();
//          textField.setBounds(150, 30, 150, 30);
          JTextField textField=new JTextField();
          textField.setBounds(30,70,100,30);
          frame.add(textField);

          JTextField textField1=new JTextField();
          textField1.setBounds(30,100,100,30);
          frame.add(textField1);

//          JButton button=new JButton("calculate square");
//         button.setBounds(30,60,100,40);
          JButton button=new JButton("Add");
          button.setBounds(150, 70, 100, 30);
          frame.add(button);

          JButton  subtract=new JButton("Substract");
          subtract.setBounds(150,100,100,30);
          frame.add(subtract);


//         JLabel label1=new JLabel("Result :");
//         label1.setBounds(30,130,300,30);
          JLabel label1=new JLabel("Result :");
          label1.setBounds(30,120,300,30);
          frame.add(label1);

//          button.addActionListener(new ActionListener() {
//               @Override
//               public void actionPerformed(ActionEvent e) {
//                    int number=Integer.parseInt(textField.getText());
//                   int square= number*number;
//                   label1.setText("square of the number is : "+ square);
         button.addActionListener(new ActionListener() {
              @Override
              public void actionPerformed(ActionEvent e) {

                   int number1=Integer.parseInt(textField.getText());
                   int number2=Integer.parseInt(textField1.getText());
                   int sum=number1+number2;
//                   int square=number*number;
//                   label1.setText("square of the number "+number +"is "+square);
//                   textField.setText("");
                   label1.setText("sum of two number"+sum);

              }
         });



         subtract.addActionListener(new ActionListener() {
              @Override
              public void actionPerformed(ActionEvent e) {
                   int number1=Integer.parseInt(textField.getText());
                   int number2=Integer.parseInt(textField1.getText());
                   int subtract=number1-number2;

//                   label1.setText("subtract of two number "+subtract);
                   JOptionPane.showMessageDialog(null,"subract of two number is"+subtract);




              }
         });


//
//
//          frame.add(label);
//          frame.add(label1);
//          frame.add(textField);
//          frame.add(button);
//          frame.setLayout(null);


     }
}