
package Employee_Management;
import java.awt.*;
import javax.swing.*;
import java.awt.event.*;
import java.sql.*;

public class View_Employee implements ActionListener
{   
    JFrame f;
    JTextField t;
    JLabel l1,l2;
    JButton b,b2;
    
    View_Employee()
    {
        f=new JFrame("View Employee");
        f.setBackground(Color.GREEN);
        f.setLayout(null);
        
        l1=new JLabel();
        l1.setBounds(0,0,700,370);
        l1.setLayout(null);
        
        ImageIcon img = new ImageIcon(ClassLoader.getSystemResource("Employee_Management/Icon/2.jpg"));
        Image img1 = img.getImage().getScaledInstance(700, 370, Image.SCALE_DEFAULT);
        ImageIcon ic1 = new ImageIcon(img1);
        l1.setIcon(ic1);
        
l2=new JLabel("Employee Id");
l2.setVisible(true);
l2.setBounds(100,100,200,40);
l2.setForeground(Color.white);
Font F1 = new Font("Airial",Font.BOLD,30);
l2.setFont(F1);
l1.add(l2);
f.add(l1);

t=new JTextField();
t.setBounds(300,105,250,30);
l1.add(t);

b=new JButton("Search");
b.setBounds(200, 180, 100, 35);
b.addActionListener(this);
l1.add(b);

b2=new JButton("Cancel");
b2.setBackground(Color.RED);
b2.setForeground(Color.WHITE);
b2.addActionListener(this);
b2.setBounds(350, 180, 100, 35);
l1.add(b2);

f.setSize(700,370);
f.setLocation(400,200);
f.setVisible(true);


    }

    
    public void actionPerformed(ActionEvent e)
    {
        if(e.getSource()==b)
        {
          f.setVisible(false);
          new View_Employee_Data(t.getText());
        }
        if(e.getSource()==b2)
            
        {
            f.setVisible(false);
            new HomePage();
        }
    }
    public static void main(String[]args)
    {
        new View_Employee();
    }
}
