
package Employee_Management;
import java.awt.*;
import javax.swing.*;
import java.awt.event.*;
import java.sql.*;

public class HomePage extends JFrame implements ActionListener {
    
   JLabel l1, l2, l3, l4, l5, l6, l7, l8, l9, l10;
    Font f,f1,f2;
    JPanel p1;
    HomePage()
    
    {
        super("Employee Home Page");
        setLocation(10, 20);
        setSize(1550,800);
        
    f=new Font("Lucida Fax",Font.BOLD,20);
    f2=new Font("Gadugi",Font.BOLD,35);
    f1=new Font("MS UI Gothic",Font.BOLD,18);
    
    ImageIcon ic=new ImageIcon(ClassLoader.getSystemResource("Employee_Management/Icon/HomePage.jpg"));
    Image img=ic.getImage().getScaledInstance(1550,800,Image.SCALE_DEFAULT);
    ImageIcon ic1=new ImageIcon(img);
    l1=new JLabel(ic1);
    
JMenuBar m1 = new JMenuBar();
JMenu men1 = new JMenu("Profile");
JMenuItem ment1 = new JMenuItem("Complete Profile");
JMenuItem ment2 = new JMenuItem("View Profile");

JMenu men2 = new JMenu("Manage");
JMenuItem ment3 = new JMenuItem("Update Details");

JMenu men3 = new JMenu("Attendance");
JMenuItem ment5 = new JMenuItem("Take Attendance");
JMenuItem ment6 = new JMenuItem("View Attendance");

JMenu men4 = new JMenu("Leaves");
JMenuItem ment7 = new JMenuItem("Apply Leaves");
JMenuItem ment8 = new JMenuItem("View Leaves");

JMenu men5 = new JMenu("Salary");
JMenuItem ment9 = new JMenuItem("Add Salary");
JMenuItem ment10 = new JMenuItem("Generate Salary Slip");

JMenu men6 = new JMenu("Exit");
JMenuItem ment11 = new JMenuItem("Logout");

JMenu men7 = new JMenu("Delete");
JMenuItem ment12 = new JMenuItem("Delete Employee");



men1.add(ment1);
men1.add(ment2);
men2.add(ment3);
men3.add(ment5);
men3.add(ment6);
men4.add(ment7);
men4.add(ment8);
men5.add(ment9);
men5.add(ment10);
men6.add(ment11);
men7.add(ment12);

m1.add(men1);
m1.add(men2);
m1.add(men3);
m1.add(men4);
m1.add(men5);
m1.add(men7);
m1.add(men6);

men1.setFont(f);
men2.setFont(f);
men3.setFont(f);
men4.setFont(f);
men5.setFont(f);
men6.setFont(f);
men7.setFont(f);

ment1.setFont(f1);
ment2.setFont(f1);
ment3.setFont(f1);
ment5.setFont(f1);
ment6.setFont(f1);
ment7.setFont(f1);
ment8.setFont(f1);
ment9.setFont(f1);
ment10.setFont(f1);
ment11.setFont(f1);
ment12.setFont(f1);



m1.setBackground(Color.BLACK);

men1.setBackground(Color.WHITE);
men2.setBackground(Color.WHITE);
men3.setBackground(Color.WHITE);
men4.setBackground(Color.WHITE);
men5.setBackground(Color.WHITE);
men7.setBackground(Color.WHITE);
men6.setBackground(Color.RED);


men1.setOpaque(true);
men2.setOpaque(true);
men3.setOpaque(true);
men4.setOpaque(true);
men5.setOpaque(true);
men7.setOpaque(true);

men6.setOpaque(true);




ment1.setBackground(Color.BLACK);
ment2.setBackground(Color.BLACK);
ment3.setBackground(Color.BLACK);
ment5.setBackground(Color.BLACK);
ment6.setBackground(Color.BLACK);
ment6.setBackground(Color.BLACK);
ment7.setBackground(Color.BLACK);
ment8.setBackground(Color.BLACK);
ment9.setBackground(Color.BLACK);
ment10.setBackground(Color.BLACK);
ment11.setBackground(Color.BLACK);
ment12.setBackground(Color.BLACK);

ment1.setForeground(Color.YELLOW);
ment2.setForeground(Color.YELLOW);
ment3.setForeground(Color.YELLOW);
ment5.setForeground(Color.YELLOW);
ment6.setForeground(Color.YELLOW);
ment7.setForeground(Color.YELLOW);
ment8.setForeground(Color.YELLOW);
ment9.setForeground(Color.YELLOW);
ment10.setForeground(Color.YELLOW);
ment11.setForeground(Color.YELLOW);
ment12.setForeground(Color.YELLOW);


ment1.addActionListener(this);
ment2.addActionListener(this);
ment3.addActionListener(this);
ment5.addActionListener(this);
ment6.addActionListener(this);
ment7.addActionListener(this);
ment8.addActionListener(this);
ment9.addActionListener(this);
ment10.addActionListener(this);
ment11.addActionListener(this);
ment12.addActionListener(this);





setJMenuBar(m1);
add(l1);





    
    
    }

    
    public void actionPerformed(ActionEvent e) 
    {
       String comnd=e.getActionCommand();
       if(comnd.equals("Complete Profile"))
       {
          new Add_Employee(); 
       }  
       
      else if (comnd.equals("View Profile"))
      {
        new View_Employee();
      }
      else if (comnd.equals("Update Details"))
      {
         new Update_Details_Data().setVisible(true);
      }
      else if (comnd.equals("Take Attendance"))
      {
       new Employee_Attendance().setVisible(true);
      }
      else if (comnd.equals("View Attendance"))
      {
      new View_Attendance().setVisible(true);
      }
      else if (comnd.equals("Apply Leaves"))
      {
        new Apply_Leave().setVisible(true);
      }
      else if (comnd.equals("View Leaves"))
      {
        new View_Leaves().setVisible(true);
      }
      else if (comnd.equals("Add Salary"))
      {
        new Salary().setVisible(true);
      }
      else if (comnd.equals("Generate Salary Slip"))
      {
        new Generate_Payslip().setVisible(true);
      }
      else if (comnd.equals("Delete Employee"))
      {
      new Delete_Employee().setVisible(true);
      }
      else if (comnd.equals("Logout"))
      {
         System.exit(0);
      }
        
           }
    
   public static void main(String[] args)

    {
      new  HomePage().setVisible(true);
    }
            
    
}
