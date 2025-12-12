package Employee_Management;

import java.awt.*;
import javax.swing.*;
import java.awt.event.*;
import java.sql.*;

public class View_Leaves extends JFrame implements ActionListener {

    JTable t;
    JButton bt1;
    JTextField tf1;
    JPanel p1, p2, p3;

    String columns[] = {"Employee ID", "Name", "Email", "Start Date", "End Date", "Reason", "Apply Date"};
    String data[][] = new String[100][7];

    int i = 0;
    Font f, f1;
    JLabel l1, l2;

    
    View_Leaves() {
        super("All Employee Leave Records");
        loadLeaveData("SELECT * FROM apply_leave");
        setupGUI();
    }

   
    View_Leaves(String eid) {
        super("Leave Records for Employee ID: " + eid);
        loadLeaveData("SELECT * FROM apply_leave WHERE eid='" + eid + "'");
        setupGUI();
    }

   
    void loadLeaveData(String query) {

        f = new Font("MS UI Gothic", Font.BOLD, 16);

        try {
            ConnectionClass obj = new ConnectionClass();
            ResultSet rs = obj.stm.executeQuery(query);

            i = 0;

            while (rs.next()) {
                data[i][0] = rs.getString("eid");
                data[i][1] = rs.getString("name");
                data[i][2] = rs.getString("email");
                data[i][3] = rs.getString("start_date");
                data[i][4] = rs.getString("end_date");
                data[i][5] = rs.getString("reason");
                data[i][6] = rs.getString("apply_date");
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

        l1 = new JLabel("Search Leave Records");
        l1.setHorizontalAlignment(JLabel.CENTER);
        l1.setFont(f1);
        l1.setForeground(Color.YELLOW);

        l2 = new JLabel("Employee ID");
        l2.setFont(f1);
        l2.setForeground(Color.GRAY);

        tf1 = new JTextField();
        tf1.setFont(f);

        bt1 = new JButton("Search");
        bt1.setBackground(Color.BLACK);
        bt1.setForeground(Color.RED);
        bt1.addActionListener(this);

        p1 = new JPanel(new GridLayout(1, 1));
        p1.add(l1);
        p1.setBackground(Color.BLACK);

        p2 = new JPanel(new GridLayout(1, 3, 10, 10));
        p2.add(l2);
        p2.add(tf1);
        p2.add(bt1);
        p2.setBackground(Color.BLACK);

        p3 = new JPanel(new GridLayout(2, 1));
        p3.add(p1);
        p3.add(p2);
        p3.setBackground(Color.BLACK);

        add(js, BorderLayout.CENTER);
        add(p3, BorderLayout.SOUTH);

        setSize(1480, 450);
        setLocation(0, 30);
    }

    
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == bt1) {
            String eid = tf1.getText().trim();

            if (eid.equals("")) {
                JOptionPane.showMessageDialog(this, "Please enter Employee ID!");
                return;
            }

            try {
                ConnectionClass obj = new ConnectionClass();
                ResultSet rs = obj.stm.executeQuery(
                        "SELECT * FROM apply_leave WHERE eid='" + eid + "'");

                
                if (!rs.next()) {
                    JOptionPane.showMessageDialog(this,
                            "No leave records found for Employee ID: " + eid);
                    return;   
                }

              
                new View_Leaves(eid).setVisible(true);

            } catch (Exception ex) {
                ex.printStackTrace();
            }
        }
    }

    public static void main(String[] args) {
        new View_Leaves().setVisible(true);
    }
}
