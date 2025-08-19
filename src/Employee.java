import javax.swing.*;
import java.awt.event.*;
import java.io.FileWriter;
import java.io.IOException;

public class Employee {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Employee Form");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(500, 600);
        frame.setLayout(null);

        // First Name
        JLabel firstLabel = new JLabel("First Name:");
        firstLabel.setBounds(30, 30, 100, 25);
        frame.add(firstLabel);

        JTextField firstField = new JTextField();
        firstField.setBounds(150, 30, 200, 25);
        frame.add(firstField);

        // Last Name
        JLabel lastLabel = new JLabel("Last Name:");
        lastLabel.setBounds(30, 70, 100, 25);
        frame.add(lastLabel);

        JTextField lastField = new JTextField();
        lastField.setBounds(150, 70, 200, 25);
        frame.add(lastField);

        // Phone
        JLabel phoneLabel = new JLabel("Phone No:");
        phoneLabel.setBounds(30, 110, 100, 25);
        frame.add(phoneLabel);

        JTextField phoneField = new JTextField();
        phoneField.setBounds(150, 110, 200, 25);
        frame.add(phoneField);

        // Gender
        JLabel genderLabel = new JLabel("Gender:");
        genderLabel.setBounds(30, 150, 100, 25);
        frame.add(genderLabel);

        JRadioButton maleBtn = new JRadioButton("Male");
        maleBtn.setBounds(150, 150, 70, 25);
        frame.add(maleBtn);

        JRadioButton femaleBtn = new JRadioButton("Female");
        femaleBtn.setBounds(220, 150, 80, 25);
        frame.add(femaleBtn);

        ButtonGroup genderGroup = new ButtonGroup();
        genderGroup.add(maleBtn);
        genderGroup.add(femaleBtn);

        // DOB
        JLabel dobLabel = new JLabel("Date of Birth:");
        dobLabel.setBounds(30, 190, 100, 25);
        frame.add(dobLabel);

        String[] days = new String[31];
        for (int i = 0; i < 31; i++) {
            days[i] = Integer.toString(i + 1);
        }
        JComboBox<String> dayCombo = new JComboBox<>(days);
        dayCombo.setBounds(150, 190, 50, 25);
        frame.add(dayCombo);

        String[] months = {
                "Jan", "Feb", "Mar", "Apr", "May", "Jun",
                "Jul", "Aug", "Sep", "Oct", "Nov", "Dec"
        };
        JComboBox<String> monthCombo = new JComboBox<>(months);
        monthCombo.setBounds(210, 190, 70, 25);
        frame.add(monthCombo);

        String[] years = new String[30];
        for (int i = 0; i < 30; i++) {
            years[i] = Integer.toString(1995 + i);
        }
        JComboBox<String> yearCombo = new JComboBox<>(years);
        yearCombo.setBounds(290, 190, 70, 25);
        frame.add(yearCombo);

        // Address
        JLabel addressLabel = new JLabel("Address:");
        addressLabel.setBounds(30, 230, 100, 25);
        frame.add(addressLabel);

        JTextField addressField = new JTextField();
        addressField.setBounds(150, 230, 200, 25);
        frame.add(addressField);

        // Terms
        JCheckBox termsCheck = new JCheckBox("Accept terms and conditions");
        termsCheck.setBounds(30, 270, 250, 25);
        frame.add(termsCheck);

        // Submit Button
        JButton submitBtn = new JButton("Submit");
        submitBtn.setBounds(150, 320, 100, 30);
        frame.add(submitBtn);

        // Action Listener
        submitBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                if (!termsCheck.isSelected()) {
                    JOptionPane.showMessageDialog(frame, "Please accept the terms and conditions.");
                    return;
                }

                String fname = firstField.getText();
                String lname = lastField.getText();
                String phone = phoneField.getText();
                String gender = maleBtn.isSelected() ? "Male" : (femaleBtn.isSelected() ? "Female" : "Not selected");
                String day = (String) dayCombo.getSelectedItem();
                String month = (String) monthCombo.getSelectedItem();
                String year = (String) yearCombo.getSelectedItem();
                String dob = day + " " + month + " " + year;
                String address = addressField.getText();

                try {
                    FileWriter writer = new FileWriter("user_data.txt");
                    writer.write("First Name: " + fname + "\n");
                    writer.write("Last Name: " + lname + "\n");
                    writer.write("Phone: " + phone + "\n");
                    writer.write("Gender: " + gender + "\n");
                    writer.write("Date of Birth: " + dob + "\n");
                    writer.write("Address: " + address + "\n");
                    writer.close();
                    JOptionPane.showMessageDialog(frame, "Data saved successfully to file!");
                } catch (IOException ex) {
                    ex.printStackTrace();
                    JOptionPane.showMessageDialog(frame, "Error writing to file!");
                }
            }
        });

        frame.setVisible(true);
    }
}