import javax.swing.*;
import java.awt.event.*;
import java.io.FileWriter;
import java.io.IOException;

public class FlightBookingGUI {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Flight Booking System");
        frame.setSize(400, 300);
        frame.setLayout(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Labels
        JLabel nameLabel = new JLabel("Passenger Name:");
        nameLabel.setBounds(30, 30, 120, 30);
        frame.add(nameLabel);

        JLabel flightLabel = new JLabel("Flight Number:");
        flightLabel.setBounds(30, 70, 120, 30);
        frame.add(flightLabel);

        JLabel seatLabel = new JLabel("Seat Preference:");
        seatLabel.setBounds(30, 110, 120, 30);
        frame.add(seatLabel);

        // Text fields
        JTextField nameField = new JTextField();
        nameField.setBounds(160, 30, 180, 30);
        frame.add(nameField);

        JTextField flightField = new JTextField();
        flightField.setBounds(160, 70, 180, 30);
        frame.add(flightField);

        // Combo box
        String[] seats = {"Window", "Aisle", "Middle"};
        JComboBox<String> seatBox = new JComboBox<>(seats);
        seatBox.setBounds(160, 110, 180, 30);
        frame.add(seatBox);

        // Checkbox
        JCheckBox agreeBox = new JCheckBox("I agree to baggage rules");
        agreeBox.setBounds(30, 150, 250, 30);
        frame.add(agreeBox);

        // Button
        JButton confirmBtn = new JButton("Confirm Booking");
        confirmBtn.setBounds(120, 190, 150, 30);
        frame.add(confirmBtn);

        // Button action
        confirmBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                if (agreeBox.isSelected()) {
                    String name = nameField.getText();
                    String flight = flightField.getText();
                    String seat = (String) seatBox.getSelectedItem();

                    try (FileWriter writer = new FileWriter("flight.txt", true)) {
                        writer.write(name + ", " + flight + ", " + seat + "\n");
                        JOptionPane.showMessageDialog(frame, "Booking Confirmed!");
                    } catch (IOException ex) {
                        JOptionPane.showMessageDialog(frame, "Error saving data.");
                    }
                } else {
                    JOptionPane.showMessageDialog(frame, "Accept baggage rules first.");
                }
            }
        });

        frame.setVisible(true);
    }
}