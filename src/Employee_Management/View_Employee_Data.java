package Employee_Management;

import java.awt.*;
import javax.swing.*;
import java.awt.event.*;
import java.sql.*;

public class View_Employee_Data implements ActionListener {

    JFrame f;
    JLabel id8, id, aid, id1, aid1, id2, aid2, id3, aid3, id4, aid4, id5, aid5, id6, aid6, id7, aid7, id9;
    String emp_id, name, father, address, phone, email, education, post, age, dob, nid;
    JButton b1, b2;

    View_Employee_Data(String Eid) {

        
        try {
            ConnectionClass obj = new ConnectionClass();
            String s = "SELECT * FROM employee WHERE Eid='" + Eid + "'";
            ResultSet rs = obj.stm.executeQuery(s);

            if (rs.next()) {
                name = rs.getString("name");
                father = rs.getString("fname");
                age = rs.getString("age");
                dob = rs.getString("dob");
                address = rs.getString("address");
                phone = rs.getString("phone");
                email = rs.getString("email");
                education = rs.getString("education");
                post = rs.getString("post");
                nid = rs.getString("nid");
                emp_id = rs.getString("eid");
            }

        } catch (Exception ex) {
            ex.printStackTrace();
        }

       
        f = new JFrame("Display Employee Details");
        f.setSize(595, 642);
        f.setLocation(450, 200);
        f.setLayout(null); // We use absolute layout

        
        id9 = new JLabel();
        id9.setBounds(0, 0, 595, 642);
        id9.setLayout(null);

        ImageIcon img = new ImageIcon("src/Employee_Management/Icon/8.jpeg");
        Image image = img.getImage().getScaledInstance(595, 642, Image.SCALE_SMOOTH);
        id9.setIcon(new ImageIcon(image));

        f.add(id9);

       
        id8 = new JLabel("Employee Details");
        id8.setBounds(160, 10, 300, 40);
        id8.setFont(new Font("Arial", Font.BOLD, 28));
        id9.add(id8);

       
        id = new JLabel("Employee Id:");
        id.setBounds(100, 80, 200, 30);
        id.setFont(new Font("serif", Font.BOLD, 20));
        id9.add(id);

        aid = new JLabel(emp_id);
        aid.setBounds(320, 80, 200, 30);
        aid.setFont(new Font("serif", Font.BOLD, 20));
        id9.add(aid);

        
        id1 = new JLabel("Name:");
        id1.setBounds(100, 130, 200, 30);
        id1.setFont(new Font("serif", Font.BOLD, 20));
        id9.add(id1);

        aid1 = new JLabel(name);
        aid1.setBounds(320, 130, 200, 30);
        aid1.setFont(new Font("serif", Font.BOLD, 20));
        id9.add(aid1);

        
        id2 = new JLabel("Father's Name:");
        id2.setBounds(100, 180, 200, 30);
        id2.setFont(new Font("serif", Font.BOLD, 20));
        id9.add(id2);

        aid2 = new JLabel(father);
        aid2.setBounds(320, 180, 200, 30);
        aid2.setFont(new Font("serif", Font.BOLD, 20));
        id9.add(aid2);

        
        id3 = new JLabel("Address:");
        id3.setBounds(100, 230, 200, 30);
        id3.setFont(new Font("serif", Font.BOLD, 20));
        id9.add(id3);

        aid3 = new JLabel(address);
        aid3.setBounds(320, 230, 250, 30);
        aid3.setFont(new Font("serif", Font.BOLD, 20));
        id9.add(aid3);

        
        id4 = new JLabel("Mobile No:");
        id4.setBounds(100, 280, 200, 30);
        id4.setFont(new Font("serif", Font.BOLD, 20));
        id9.add(id4);

        aid4 = new JLabel(phone);
        aid4.setBounds(320, 280, 200, 30);
        aid4.setFont(new Font("serif", Font.BOLD, 20));
        id9.add(aid4);

        
        id5 = new JLabel("Email Id:");
        id5.setBounds(100, 330, 200, 30);
        id5.setFont(new Font("serif", Font.BOLD, 20));
        id9.add(id5);

        aid5 = new JLabel(email);
        aid5.setBounds(320, 330, 250, 30);
        aid5.setFont(new Font("serif", Font.BOLD, 20));
        id9.add(aid5);

      
        id6 = new JLabel("Education:");
        id6.setBounds(100, 380, 200, 30);
        id6.setFont(new Font("serif", Font.BOLD, 20));
        id9.add(id6);

        aid6 = new JLabel(education);
        aid6.setBounds(320, 380, 200, 30);
        aid6.setFont(new Font("serif", Font.BOLD, 20));
        id9.add(aid6);

      
        id7 = new JLabel("Job Post:");
        id7.setBounds(100, 430, 200, 30);
        id7.setFont(new Font("serif", Font.BOLD, 20));
        id9.add(id7);

        aid7 = new JLabel(post);
        aid7.setBounds(320, 430, 200, 30);
        aid7.setFont(new Font("serif", Font.BOLD, 20));
        id9.add(aid7);

        
        b1 = new JButton("Print");
        b1.setBounds(150, 520, 120, 35);
        b1.setBackground(Color.BLACK);
        b1.setForeground(Color.WHITE);
        b1.addActionListener(this);
        id9.add(b1);

        b2 = new JButton("Cancel");
        b2.setBounds(320, 520, 120, 35);
        b2.setBackground(Color.RED);
        b2.setForeground(Color.WHITE);
        b2.addActionListener(this);
        id9.add(b2);

      
        f.setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == b1) {
            JOptionPane.showMessageDialog(null, "Printed Successfully");
            f.setVisible(false);
            new HomePage();
        }

        if (e.getSource() == b2) {
            f.setVisible(false);
            new View_Employee();
        }
    }

    public static void main(String[] args) {
        new View_Employee_Data("print data"); 
    }
}