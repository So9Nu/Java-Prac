import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.FileWriter;
import java.io.IOException;

public class Form {
    public static  void main(String[] args) throws IOException
    {
//        JFrame frame = new JFrame("Form");
//        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
//        frame.setSize(700, 700);
//        frame.setLayout(null); // important for absolute positioning
        JFrame frame = new JFrame("Form");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(700,700);
        frame.setLayout(null);



        // Name Label
//        JLabel nameLabel = new JLabel("Name");
//        nameLabel.setBounds(30, 50, 100, 30);
//        frame.add(nameLabel);
        JLabel nameLabel = new JLabel("First Name");
        nameLabel.setBounds(30,10,100,30);
        frame.add(nameLabel);

        JTextField textField1=new JTextField();
        textField1.setBounds(100,10,200,30);
        frame.add(textField1);

        JLabel nameLabel1=new JLabel("Last Name");
        nameLabel1.setBounds(30,50,100,30);
        frame.add(nameLabel1);

        JTextField nameTextField= new JTextField();
        nameTextField.setBounds(100,50,200,30);
        frame.add(nameTextField);

        // Mobile Label
//        JLabel mobileLabel = new JLabel("Mobile");
//        mobileLabel.setBounds(30, 90, 100, 30);
//        frame.add(mobileLabel);
        JLabel mobileLabel =new JLabel("Phone No.");
        mobileLabel.setBounds(30,90,100,30);
        frame.add(mobileLabel);

//        JTextField mobileTextField= new JTextField();
//        mobileTextField.setBounds(100,90,200,30);
//        frame.add(mobileTextField);

        JTextField mobileTextField=new JTextField();
        mobileTextField.setBounds(100,90,200,30);
        frame.add(mobileTextField);

        // Gender Label
//        JLabel genderLabel = new JLabel("Gender");
//        genderLabel.setBounds(30, 130, 100, 30);
//        frame.add(genderLabel);
        JLabel genderLabel=new JLabel("Gender");
        genderLabel.setBounds(30,130,100,30);
        frame.add(genderLabel);

        // Radio Buttons
//        JRadioButton maleBtn = new JRadioButton("Male");
//        maleBtn.setBounds(100, 130, 80, 30); // wider width
//
//        JRadioButton femaleBtn = new JRadioButton("Female");
//        femaleBtn.setBounds(180, 130, 100, 30); // correct button used
        JRadioButton maleBtn=new JRadioButton("Male");
        maleBtn.setBounds(100,130,80,30);
        frame.add(maleBtn);

        JRadioButton femaleBtn=new JRadioButton("Female");
        femaleBtn.setBounds(180,130,80,30);
        frame.add(femaleBtn);

        JRadioButton OtherBtn=new JRadioButton("Others");
        OtherBtn.setBounds(260,130,80,30);
        frame.add(OtherBtn);


        // Group the radio buttons
//        ButtonGroup genderGroup = new ButtonGroup();
//        genderGroup.add(maleBtn);
//        genderGroup.add(femaleBtn);
        ButtonGroup GenderGroup=new ButtonGroup();
        GenderGroup.add(maleBtn);
        GenderGroup.add(femaleBtn);
        GenderGroup.add(OtherBtn);


//        JLabel birthDate= new JLabel("Birth of Date");
//        birthDate.setBounds(30,170,100,30);
//        frame.add(birthDate);
        JLabel birthDate=new JLabel("DOB");
        birthDate.setBounds(30,170,100,30);
        frame.add(birthDate);

//        String [] days=new String[32];
//        for(int i=0;i<32;i++)
//        {
//            days[i]=Integer.toString(i+1);
//        }
        String[] days=new String[32];
        for (int i=0;i<32;i++){
            days[i]=Integer.toString(i+1);
        }

//        JComboBox<String> daysCombo= new JComboBox<String>(days);
//        daysCombo.setBounds(100,170,100,30);
//        frame.add(daysCombo);
        JComboBox<String> daysCombo=new JComboBox<String>(days);
        daysCombo.setBounds(100,170,100,30);
        frame.add(daysCombo);

//        String[] months=  {"January","february"};
//        JComboBox<String> monthsCombo= new JComboBox<>(months);
//        monthsCombo.setBounds(200,170,100,30);
//        frame.add(monthsCombo);
        String[] month={"Jan","Feb","Mar","May","Apr","Jun","Jul","Aug","Sep","Oct","Nov","Dec"};
        JComboBox<String> monthCombo=new JComboBox<String>(month);
        monthCombo.setBounds(200,170,100,30);
        frame.add(monthCombo);

//        String[] year={"2001","2002"};
//        JComboBox<String> yearCombo= new JComboBox<>(year);
//        yearCombo.setBounds(300,170,100,30);
//        frame.add(yearCombo);
        String[] year={"2000","2001","2002","2003","2004","2005","2006","2007","2008","2009","2010"};
        JComboBox<String> yearCombo=new JComboBox<>(year);
        yearCombo.setBounds(300,170,100,30);
        frame.add(yearCombo);

        JLabel addressLabel=new JLabel("Address");
        addressLabel.setBounds(30,210,100,30);
        frame.add(addressLabel);

        JTextField addressTextField=new JTextField();
        addressTextField.setBounds(140,210,100,30);
        frame.add(addressTextField);

//        JLabel addressLabel=new JLabel("Address");
//        addressLabel.setBounds(30,210,100,30);
//        frame.add(addressLabel);
//
//        JTextField addressTextField= new JTextField();
//        addressTextField.setBounds(140,210,100,30);
//        frame.add(addressTextField);
        JCheckBox checkBox=new JCheckBox("Please accept terms and condition ");
        checkBox.setBounds(40,250,400,30);
        frame.add(checkBox);

        JButton submitBtn=new JButton("submit");
        submitBtn.setBounds(40,290,100,30);
        frame.add(submitBtn);
//
//        JCheckBox checkBox= new JCheckBox("Please accept terms and condition");
//        checkBox.setBounds(40,250,400,30);
//        frame.add(checkBox);
//
//        JButton submitBtn=new JButton("Submit");
//        submitBtn.setBounds(40,290,100,30);
//        frame.add(submitBtn);


//
        submitBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
        if(!checkBox.isSelected()){
                JOptionPane.showMessageDialog(null,"accept terms and conditon");
            }
        else{
            String name=textField1.getText();
            String nameTextFieldText=nameTextField.getText();
            String mobile=mobileTextField.getText();
            String address=addressTextField.getText();
            String days=(String) daysCombo.getSelectedItem();
            String month=(String) monthCombo.getSelectedItem();
            String year=(String) yearCombo.getSelectedItem();
            String birth=days+month+year;
            String gender="";

            if(maleBtn.isSelected()){
                gender="Male";

            } else if(femaleBtn.isSelected()){
                gender="Female";

            }else if (OtherBtn.isSelected()){
                gender="Others";
            }else {
                gender="Not selected";
            }
            try{
                FileWriter writer= new FileWriter("user_data-txt");
                writer.write("name " + name +"last"+ name  +"address" +  address + "gender" + gender + "birth of date " +birth);
                JOptionPane.showMessageDialog(null,"your form has been succesfully submitted");
                writer.close();
            }
            catch (IOException ex){
                throw new RuntimeException(ex);
            }
            }}




        });
//               {
//                   JOptionPane.showMessageDialog(null,"accept the terms and conditon");
//               }
//               else{
//                   String name=nameTextField.getText();
//                   String mobile=mobileTextField.getText();
//                   String address=addressTextField.getText();
//                   String days=(String) daysCombo.getSelectedItem();
//                   String month=(String) monthCombo.getSelectedItem();
//                   String year=(String) yearCombo.getSelectedItem();
//                   String birth=days+month+year;
//                   String gender = "";
//
//                   if (maleBtn.isSelected()) {
//                       gender = "Male";
//                   } else if (femaleBtn.isSelected()) {
//                       gender = "Female";
//                   } else {
//                       gender = "Not selected";
//                   }
//
//
//                   try {
//                       FileWriter writer = new FileWriter("user_data.txt");
//                       writer.write("name " + name + "address" +  address + "gender" + gender + "birth of date " +birth);
//
//                       JOptionPane.showMessageDialog(null,"Your form has been submitted");
//                       writer.close();
//
//
//
//                   } catch (IOException ex) {
//                       throw new RuntimeException(ex);
//                   }
//
//
//               }
//            }
//        });
        // Add buttons to frame
//        frame.add(maleBtn);
//        frame.add(femaleBtn);

        // Show frame
        frame.setVisible(true);
    }
}
