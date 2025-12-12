package Employee_Management;

import java.awt.*;
import javax.swing.*;
import java.awt.event.*;
import java.sql.*;

public class Apply_Leave extends JFrame implements ActionListener {

    JLabel l1, l2, l3, l4, l5, l6, l7, l8;
    JButton bt1, bt2;
    JPanel p1, p2, p3;
    JTextField tf1, tf2, tf3, tf4;
    Font f, f1;
    Choice ch1, ch2;

    Apply_Leave() {

        super("Apply Employee Leave");
        setLocation(450, 50);
        setSize(950, 450);
        setResizable(false);

        f = new Font("Arial", Font.BOLD, 25);
        f1 = new Font("Arial", Font.BOLD, 16);

        l1 = new JLabel("Apply Employee Leave");
        l2 = new JLabel("Select Employee ID");
        l3 = new JLabel("Name");
        l4 = new JLabel("Email");
        l5 = new JLabel("Start Date");
        l6 = new JLabel("End Date");
        l7 = new JLabel("Leave Reason");

        tf1 = new JTextField();
        tf2 = new JTextField();
        tf3 = new JTextField();
        tf4 = new JTextField();

        bt1 = new JButton("Submit");
        bt2 = new JButton("Close");

        bt1.addActionListener(this);
        bt2.addActionListener(this);

        bt1.setForeground(Color.WHITE);
        bt2.setForeground(Color.WHITE);
        bt1.setBackground(Color.BLACK);
        bt2.setBackground(Color.RED);

        
        ch1 = new Choice();
        try {
            ConnectionClass obj = new ConnectionClass();
            ResultSet rest = obj.stm.executeQuery("SELECT Eid FROM employee");
            while (rest.next()) {
                ch1.add(rest.getString("Eid"));
            }
        } catch (Exception ex) { ex.printStackTrace(); }

        
        ch2 = new Choice();
        ch2.add("Employee Health Issue");
        ch2.add("Family Member Health Issue");
        ch2.add("Function / Celebration");
        ch2.add("Party");
        ch2.add("Personal Things");
        ch2.add("Others");

       
        l1.setFont(f);
        l2.setFont(f1); l3.setFont(f1); l4.setFont(f1);
        l5.setFont(f1); l6.setFont(f1); l7.setFont(f1);

        ch1.setFont(f1);
        ch2.setFont(f1);
        tf1.setFont(f1); tf2.setFont(f1);
        tf3.setFont(f1); tf4.setFont(f1);
        bt1.setFont(f1); bt2.setFont(f1);

        tf1.setEditable(false);
        tf2.setEditable(false);

        
        p1 = new JPanel(new GridLayout(1, 1, 10, 10));
        l1.setHorizontalAlignment(JLabel.CENTER);
        p1.add(l1);

        
        p2 = new JPanel(new GridLayout(7, 2, 10, 10));
        p2.add(l2); p2.add(ch1);
        p2.add(l3); p2.add(tf1);
        p2.add(l4); p2.add(tf2);
        p2.add(l5); p2.add(tf3);
        p2.add(l6); p2.add(tf4);
        p2.add(l7); p2.add(ch2);
        p2.add(bt1); p2.add(bt2);

       
        p3 = new JPanel();
        ImageIcon img = new ImageIcon(ClassLoader.getSystemResource("Employee_Management/Icon/5.jpg"));
        Image img1 = img.getImage().getScaledInstance(250, 400, Image.SCALE_DEFAULT);
        l8 = new JLabel(new ImageIcon(img1));
        p3.add(l8);

        setLayout(new BorderLayout(10, 10));
        add(p1, BorderLayout.NORTH);
        add(p3, BorderLayout.CENTER);
        add(p2, BorderLayout.WEST);

        
        ch1.addItemListener(e -> loadEmployeeInfo());
    }

 
    void loadEmployeeInfo() {
        try {
            ConnectionClass obj = new ConnectionClass();
            String eid = ch1.getSelectedItem();
            ResultSet rs = obj.stm.executeQuery("SELECT * FROM employee WHERE Eid='" + eid + "'");
            if (rs.next()) {
                tf1.setText(rs.getString("name"));
                tf2.setText(rs.getString("email"));
            }
        } catch (Exception ex) { ex.printStackTrace(); }
    }

    
    @Override
    public void actionPerformed(ActionEvent e) {

        
        if (e.getSource() == bt2) {
            setVisible(false);
            return;
        }

        
        if (e.getSource() == bt1) {

            String eid = ch1.getSelectedItem();
            String name = tf1.getText();
            String email = tf2.getText();
            String start = tf3.getText();
            String end = tf4.getText();
            String reason = ch2.getSelectedItem();
            String applyDate = new java.util.Date().toString();

            if (start.isEmpty() || end.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Start/End Date cannot be empty!");
                return;
            }

            try {
                ConnectionClass obj = new ConnectionClass();
                String q = "INSERT INTO apply_leave VALUES('" + eid + "','" + name + "','" + email + "','" 
                        + start + "','" + end + "','" + reason + "','" + applyDate + "')";

                int result = obj.stm.executeUpdate(q);

                if (result == 1) {
                    JOptionPane.showMessageDialog(this, "Leave Applied Successfully!");
                    setVisible(false);
                } else {
                    JOptionPane.showMessageDialog(this, "Error! Please check details.");
                }

            } catch (Exception ex) {
                ex.printStackTrace();
            }
        }
    }

    public static void main(String args[]) {
        new Apply_Leave().setVisible(true);
    }
}