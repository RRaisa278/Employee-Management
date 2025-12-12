package Employee_Management;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class Delete_Employee extends JFrame implements ActionListener {

    JTable t;
    JButton btSearch, btDelete, btClose;
    JTextField tfSearch;
    JPanel p1, p2, p3;

    String columns[] = {"Employee ID", "Name", "Email", "Age", "DOB", "Post"};
    String data[][] = new String[100][6];

    int i = 0;
    Font f, f1;
    JLabel l1, l2;

    Delete_Employee() {
        super("Delete Employee Record");
        loadEmployeeData("SELECT * FROM employee");
        setupGUI();
    }

    Delete_Employee(String eid) {
        super("Employee Record: " + eid);
        loadEmployeeData("SELECT * FROM employee WHERE eid='" + eid + "'");
        setupGUI();
    }

    void loadEmployeeData(String query) {
        f = new Font("MS UI Gothic", Font.BOLD, 16);
        try {
            ConnectionClass obj = new ConnectionClass();
            ResultSet rs = obj.stm.executeQuery(query);
            i = 0;

            while (rs.next()) {
                data[i][0] = rs.getString("eid");
                data[i][1] = rs.getString("name");
                data[i][2] = rs.getString("email");
                data[i][3] = rs.getString("age");
                data[i][4] = rs.getString("dob");
                data[i][5] = rs.getString("post");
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

        l1 = new JLabel("Search/Delete Employee Record");
        l1.setHorizontalAlignment(JLabel.CENTER);
        l1.setFont(f1);
        l1.setForeground(Color.YELLOW);

        l2 = new JLabel("Employee ID");
        l2.setFont(f1);
        l2.setForeground(Color.GRAY);

        tfSearch = new JTextField();
        tfSearch.setFont(f);

        btSearch = new JButton("Search Employee");
        btSearch.setBackground(Color.BLACK);
        btSearch.setForeground(Color.RED);
        btSearch.addActionListener(this);

        btDelete = new JButton("Delete Employee");
        btDelete.setBackground(Color.BLACK);
        btDelete.setForeground(Color.RED);
        btDelete.addActionListener(this);

        btClose = new JButton("Close");
        btClose.setBackground(Color.BLACK);
        btClose.setForeground(Color.RED);
        btClose.addActionListener(this);

        p1 = new JPanel(new GridLayout(1, 1));
        p1.add(l1);
        p1.setBackground(Color.BLACK);

        p2 = new JPanel(new GridLayout(1, 6, 10, 10));
        p2.add(l2);
        p2.add(tfSearch);
        p2.add(btSearch);
        p2.add(new JLabel("")); 
        p2.add(btDelete);
        p2.add(btClose);
        p2.setBackground(Color.BLACK);

        p3 = new JPanel(new GridLayout(2, 1, 10, 10));
        p3.add(p1);
        p3.add(p2);
        p3.setBackground(Color.BLACK);

        add(js, BorderLayout.CENTER);
        add(p3, BorderLayout.SOUTH);

        setSize(1480, 450);
        setLocation(0, 10);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == btSearch) {
            String eid = tfSearch.getText().trim();
            if (eid.equals("")) {
                JOptionPane.showMessageDialog(this, "Please enter Employee ID!");
                return;
            }
            loadEmployeeData("SELECT * FROM employee WHERE eid='" + eid + "'");
            t.repaint();

        } else if (e.getSource() == btDelete) {
            int row = t.getSelectedRow();
            if (row == -1) {
                JOptionPane.showMessageDialog(this, "Please select an employee to delete!");
                return;
            }

            String eid = (String) t.getValueAt(row, 0);
            int confirm = JOptionPane.showConfirmDialog(this,
                    "Are you sure you want to delete Employee ID: " + eid + " from all records?",
                    "Confirm Delete", JOptionPane.YES_NO_OPTION);

            if (confirm == JOptionPane.YES_OPTION) {
                try {
                    ConnectionClass obj = new ConnectionClass();
                    // Delete from all tables where employee data exists
                    obj.stm.executeUpdate("DELETE FROM employee WHERE eid='" + eid + "'");
                    obj.stm.executeUpdate("DELETE FROM salary WHERE eid='" + eid + "'");
                    obj.stm.executeUpdate("DELETE FROM apply_leave WHERE eid='" + eid + "'");
                    obj.stm.executeUpdate("DELETE FROM attendence WHERE eid='" + eid + "'");

                    JOptionPane.showMessageDialog(this, "Employee deleted from entire database!");
                    loadEmployeeData("SELECT * FROM employee");
                    t.repaint();

                } catch (Exception ex) {
                    ex.printStackTrace();
                }
            }

        } else if (e.getSource() == btClose) {
            this.setVisible(false);
        }
    }

    public static void main(String[] args) {
        new Delete_Employee().setVisible(true);
    }
}
