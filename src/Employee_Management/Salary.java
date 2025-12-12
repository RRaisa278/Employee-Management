package Employee_Management;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class Salary extends JFrame implements ActionListener {

    JLabel l1, l2, l3, l4, l5, l6, l7, l8, l9, l10, l11;
    JTextField tname, temail, thra, tda, tmid, tpf, tbasic;
    JComboBox<String> cbid, cbmonth, cbyear;
    JButton submit, close;

    Font f1;

    Salary() {

        super("Employee Salary");

        f1 = new Font("Arial", Font.BOLD, 18);
        setLayout(null);

       
        l1 = new JLabel("Employee Salary");
        l1.setBounds(350, 20, 300, 40);
        l1.setFont(new Font("Arial", Font.BOLD, 28));
        add(l1);

        int x = 100, y = 100, gap = 50;

        
        l2 = new JLabel("Select Employee ID");
        l2.setBounds(x, y, 200, 30);
        l2.setFont(f1);
        add(l2);

        cbid = new JComboBox<>();
        cbid.setBounds(x + 220, y, 200, 30);
        add(cbid);

        
        y += gap;
        l3 = new JLabel("Name");
        l3.setBounds(x, y, 200, 30);
        l3.setFont(f1);
        add(l3);

        tname = new JTextField();
        tname.setBounds(x + 220, y, 200, 30);
        add(tname);

        
        y += gap;
        l4 = new JLabel("Email");
        l4.setBounds(x, y, 200, 30);
        l4.setFont(f1);
        add(l4);

        temail = new JTextField();
        temail.setBounds(x + 220, y, 200, 30);
        add(temail);

        
        y += gap;
        l5 = new JLabel("HRA");
        l5.setBounds(x, y, 200, 30);
        l5.setFont(f1);
        add(l5);

        thra = new JTextField();
        thra.setBounds(x + 220, y, 200, 30);
        add(thra);

        
        y += gap;
        l6 = new JLabel("DA");
        l6.setBounds(x, y, 200, 30);
        l6.setFont(f1);
        add(l6);

        tda = new JTextField();
        tda.setBounds(x + 220, y, 200, 30);
        add(tda);

        
        y += gap;
        l7 = new JLabel("MID");
        l7.setBounds(x, y, 200, 30);
        l7.setFont(f1);
        add(l7);

        tmid = new JTextField();
        tmid.setBounds(x + 220, y, 200, 30);
        add(tmid);

        
        y += gap;
        l8 = new JLabel("PF");
        l8.setBounds(x, y, 200, 30);
        l8.setFont(f1);
        add(l8);

        tpf = new JTextField();
        tpf.setBounds(x + 220, y, 200, 30);
        add(tpf);

       
        y += gap;
        l9 = new JLabel("Basic Salary");
        l9.setBounds(x, y, 200, 30);
        l9.setFont(f1);
        add(l9);

        tbasic = new JTextField();
        tbasic.setBounds(x + 220, y, 200, 30);
        add(tbasic);

        
        y += gap;
        l10 = new JLabel("Select Month");
        l10.setBounds(x, y, 200, 30);
        l10.setFont(f1);
        add(l10);

        String months[] = {"January", "February", "March", "April", "May", "June",
                "July", "August", "September", "October", "November", "December"};

        cbmonth = new JComboBox<>(months);
        cbmonth.setBounds(x + 220, y, 200, 30);
        add(cbmonth);

        
        y += gap;
        l11 = new JLabel("Select Year");
        l11.setBounds(x, y, 200, 30);
        l11.setFont(f1);
        add(l11);

        
        String years[] = new String[51]; 
        for (int i = 0; i <= 50; i++) {
            years[i] = Integer.toString(2000 + i);
        }

        cbyear = new JComboBox<>(years);
        cbyear.setBounds(x + 220, y, 200, 30);
        add(cbyear);

        // Buttons
        submit = new JButton("Submit");
        submit.setBounds(200, 620, 150, 40);
        submit.setBackground(new Color(34, 139, 34)); 
        submit.setForeground(Color.WHITE);
        submit.addActionListener(this);
        add(submit);

        close = new JButton("Close");
        close.setBounds(400, 620, 150, 40);
        close.setBackground(new Color(178, 34, 34)); 
        close.setForeground(Color.WHITE);
        close.addActionListener(this);
        add(close);

       
        loadEmployeeIDs();

        
        cbid.addActionListener(e -> fetchEmployeeDetails());

        setSize(900, 750);
        setLocation(250, 10);
        setVisible(true);
    }

   
    void loadEmployeeIDs() {
        try {
            ConnectionClass obj = new ConnectionClass();
            ResultSet rs = obj.stm.executeQuery("SELECT eid FROM employee");

            while (rs.next()) {
                cbid.addItem(rs.getString("eid"));
            }

        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

  
    void fetchEmployeeDetails() {
        try {
            String id = (String) cbid.getSelectedItem();
            ConnectionClass obj = new ConnectionClass();
            ResultSet rs = obj.stm.executeQuery("SELECT * FROM employee WHERE eid='" + id + "'");

            if (rs.next()) {
                tname.setText(rs.getString("name"));
                temail.setText(rs.getString("email"));
            }

        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

   
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == submit) {

            String eid = (String) cbid.getSelectedItem();
            String name = tname.getText();
            String email = temail.getText();
            String hra = thra.getText();
            String da = tda.getText();
            String mid = tmid.getText();
            String pf = tpf.getText();
            String basic = tbasic.getText();
            String month = (String) cbmonth.getSelectedItem();
            String year = (String) cbyear.getSelectedItem();

            try {
                ConnectionClass obj = new ConnectionClass();
                String q = "INSERT INTO salary VALUES('" + eid + "','" + name + "','" + email + "','" +
                        hra + "','" + da + "','" + mid + "','" + pf + "','" + basic + "','" +
                        month + "','" + year + "')";
                obj.stm.executeUpdate(q);

                JOptionPane.showMessageDialog(this, "Salary Added Successfully!");

            } catch (Exception ex) {
                ex.printStackTrace();
            }
        }

        if (e.getSource() == close) {
            this.setVisible(false);
        }
    }

    public static void main(String[] args) {
        new Salary();
    }
}
