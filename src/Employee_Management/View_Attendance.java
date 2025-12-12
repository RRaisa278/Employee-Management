package Employee_Management;

import java.awt.*;
import javax.swing.*;
import java.awt.event.*;
import java.sql.*;

public class View_Attendance extends JFrame implements ActionListener {

    JTable t;
    JButton bt1;
    JTextField tf1;
    JPanel p1, p2, p3;

    String columns[] = {"Employee ID", "Name", "Email", "First Half", "Second Half", "Date"};
    String data[][] = new String[50][6];

    int i = 0, j = 0;
    Font f, f1;
    JLabel l1, l2;

    
    View_Attendance() {
        super("All Employee Attendance Records");
        loadAttendance("SELECT * FROM attendence");
        setupGUI();
    }

    
    View_Attendance(String empId) {
        super("Attendance Record for Employee ID: " + empId);
        loadAttendance("SELECT * FROM attendence WHERE eid='" + empId + "'");
        setupGUI();
    }

    
    void loadAttendance(String query) {

        f = new Font("MS UI Gothic", Font.BOLD, 17);

        try {
            ConnectionClass obj = new ConnectionClass();
            ResultSet rs = obj.stm.executeQuery(query);

            i = 0; // reset row index

            while (rs.next()) {
                data[i][0] = rs.getString("eid");
                data[i][1] = rs.getString("name");
                data[i][2] = rs.getString("email");
                data[i][3] = rs.getString("first_half");
                data[i][4] = rs.getString("second_half");
                data[i][5] = rs.getString("day_date");
                i++;
            }

        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    
    void setupGUI() {

        t = new JTable(data, columns);
        t.setBackground(Color.BLACK);
        t.setForeground(Color.WHITE);
        t.setFont(f);

        JScrollPane js = new JScrollPane(t);

        f1 = new Font("Lucida Fax", Font.BOLD, 25);

        l1 = new JLabel("Search any Employee");
        l1.setHorizontalAlignment(JLabel.CENTER);
        l1.setFont(f1);
        l1.setForeground(Color.YELLOW);

        l2 = new JLabel("Employee ID");
        l2.setFont(f1);
        l2.setForeground(Color.GRAY);

        tf1 = new JTextField();
        tf1.setFont(f);

        bt1 = new JButton("Search Employee");
        bt1.setBackground(Color.BLACK);
        bt1.setForeground(Color.RED);
        bt1.addActionListener(this); // action listener added

        p1 = new JPanel(new GridLayout(1, 1, 10, 10));
        p1.add(l1);

        p2 = new JPanel(new GridLayout(1, 3, 10, 10));
        p2.add(l2);
        p2.add(tf1);
        p2.add(bt1);

        p3 = new JPanel(new GridLayout(2, 1, 10, 10));
        p3.add(p1);
        p3.add(p2);

        p1.setBackground(Color.BLACK);
        p2.setBackground(Color.BLACK);
        p3.setBackground(Color.BLACK);

        add(p3, BorderLayout.SOUTH);
        add(js);

        setSize(1480, 400);
        setLocation(0, 10);
    }

    
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == bt1) {

            String eid = tf1.getText().trim();

            if (eid.equals("")) {
                JOptionPane.showMessageDialog(this, "Please enter Employee ID!");
                return;
            }

           
            new View_Attendance(eid).setVisible(true);
        }
    }

    
    public static void main(String args[]) {
        new View_Attendance().setVisible(true);
    }
}
          