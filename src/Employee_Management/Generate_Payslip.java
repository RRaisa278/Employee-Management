package Employee_Management;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class Generate_Payslip extends JFrame implements ActionListener {

    JLabel l1, l2, l3, ly;
    JComboBox cbid, cbmonth, cbyear;
    JButton print, close;
    JTextArea ta;
    Font f1;
    JScrollPane scrollPane;

    Generate_Payslip() {
        super("Generate Payslip");
        setLayout(null);

        f1 = new Font("Arial", Font.BOLD, 16);

      
        l1 = new JLabel("Generate Payslip");
        l1.setFont(new Font("Arial", Font.BOLD, 24));
        l1.setBounds(180, 10, 300, 30);
        add(l1);

        
        l2 = new JLabel("Employee ID:");
        l2.setFont(f1);
        l2.setBounds(50, 60, 150, 25);
        add(l2);

        cbid = new JComboBox();
        cbid.setBounds(200, 60, 150, 25);
        add(cbid);

      
        l3 = new JLabel("Month:");
        l3.setFont(f1);
        l3.setBounds(50, 100, 150, 25);
        add(l3);

        String months[] = { "January", "February", "March", "April", "May", "June",
                "July", "August", "September", "October", "November", "December" };
        cbmonth = new JComboBox(months);
        cbmonth.setBounds(200, 100, 150, 25);
        add(cbmonth);

        
        ly = new JLabel("Year:");
        ly.setFont(f1);
        ly.setBounds(50, 140, 150, 25);
        add(ly);

        String years[] = new String[51];
        for (int i = 0; i <= 50; i++)
            years[i] = Integer.toString(2000 + i);
        cbyear = new JComboBox(years);
        cbyear.setBounds(200, 140, 150, 25);
        add(cbyear);

        
        print = new JButton("Print");
        print.setBounds(100, 190, 120, 35);
        print.setBackground(Color.BLACK);
        print.setForeground(Color.WHITE);
        print.addActionListener(this);
        add(print);

        close = new JButton("Close");
        close.setBounds(250, 190, 120, 35);
        close.setBackground(Color.BLACK);
        close.setForeground(Color.WHITE);
        close.addActionListener(this);
        add(close);

        
        ta = new JTextArea();
        ta.setFont(new Font("Monospaced", Font.PLAIN, 14));
        ta.setEditable(false);
        ta.setBorder(BorderFactory.createLineBorder(Color.BLACK));

        scrollPane = new JScrollPane(ta);
        scrollPane.setBounds(50, 240, 500, 350);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
        add(scrollPane);

        
        loadEmployeeIDs();

        setSize(620, 650);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    void loadEmployeeIDs() {
        try {
            ConnectionClass obj = new ConnectionClass();
            ResultSet rs = obj.stm.executeQuery("SELECT eid FROM employee");
            while (rs.next()) {
                cbid.addItem(rs.getString("eid"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == print) {
            String eid = (String) cbid.getSelectedItem();
            String month = (String) cbmonth.getSelectedItem();
            String year = (String) cbyear.getSelectedItem();

            try {
                ConnectionClass obj = new ConnectionClass();
                String query = "SELECT * FROM salary WHERE eid='" + eid + "' AND month='" + month + "' AND year='" + year + "'";
                ResultSet rs = obj.stm.executeQuery(query);

                if (!rs.next()) {
                    ta.setText("No record found for Employee ID: " + eid + " Month: " + month + " Year: " + year);
                    return;
                }

                
                String name = rs.getString("name");
                String email = rs.getString("email");
                int hra = rs.getInt("hra");
                int da = rs.getInt("da");
                int mid = rs.getInt("mid");
                int pf = rs.getInt("pf");
                int basic = rs.getInt("basic_salary");

                int grossSalary = basic + hra + da + mid;
                double tax = grossSalary * 0.1; // 10% tax
                double netSalary = grossSalary - pf - tax;

               
                StringBuilder sb = new StringBuilder();
                sb.append("\t\tXYZ COMPANY\n");
                sb.append("\t\tEMPLOYEE PAYSLIP\n");
                sb.append("------------------------------------------------------------\n");
                sb.append(String.format("Employee ID   : %s\n", eid));
                sb.append(String.format("Name          : %s\n", name));
                sb.append(String.format("Email         : %s\n", email));
                sb.append(String.format("Month/Year    : %s/%s\n", month, year));
                sb.append("------------------------------------------------------------\n");
                sb.append(String.format("Basic Salary  : %d\n", basic));
                sb.append(String.format("HRA           : %d\n", hra));
                sb.append(String.format("DA            : %d\n", da));
                sb.append(String.format("MID           : %d\n", mid));
                sb.append("------------------------------------------------------------\n");
                sb.append(String.format("Gross Salary  : %d\n", grossSalary));
                sb.append(String.format("PF Deduction  : %d\n", pf));
                sb.append(String.format("Tax (10%%)     : %.2f\n", tax));
                sb.append("------------------------------------------------------------\n");
                sb.append(String.format("Net Salary    : %.2f\n", netSalary));
                sb.append("------------------------------------------------------------\n");
                sb.append("\t\tSignature\n");

                ta.setText(sb.toString());

            } catch (Exception ex) {
                ex.printStackTrace();
            }
        }

        if (e.getSource() == close) {
            this.setVisible(false);
        }
    }

    public static void main(String[] args) {
        new Generate_Payslip();
    }
}
