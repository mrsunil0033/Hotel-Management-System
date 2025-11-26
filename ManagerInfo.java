
import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTable;

import net.proteanit.sql.DbUtils;

public class ManagerInfo extends JFrame {
    
    ManagerInfo() {

        JPanel panel = new JPanel();
        panel.setBounds(5,5,990,590);
        panel.setBackground(new Color(3,45,48));
        panel.setLayout(null);
        add(panel);

        JTable tabel =  new JTable();
        tabel.setBounds(10,34,980,450);
        tabel.setForeground(Color.white);
        tabel.setBackground(new Color(3,45,48));
        panel.add(tabel);

        try {
            
            conn sk = new conn();
            String q = "select * from employee where job = 'Manager'";
            ResultSet result = sk.stm.executeQuery(q);
            tabel.setModel(DbUtils.resultSetToTableModel(result));



        } catch (Exception e) {
            e.printStackTrace();
        }

         JButton back = new JButton("Back");
         back.setBounds(350,500,120,30);
         back.setBackground(Color.black);
         back.setForeground(Color.white);
         panel.add(back);
         back.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e){
                setVisible(false);
            
            }
            
         });

         JLabel name = new JLabel("Name");
         name.setBounds(41,11,70,19);
         name.setForeground(Color.white);
         name.setFont(new Font("tahoma",Font.BOLD,14));
         panel.add(name);

         JLabel age = new JLabel("Age");
         age.setBounds(159,11,70,19);
         age.setForeground(Color.white);
         age.setFont(new Font("tahoma",Font.BOLD,14));
         panel.add(age);

         JLabel gender = new JLabel("Gender");
         gender.setBounds(273,11,70,19);
         gender.setForeground(Color.white);
         gender.setFont(new Font("tahoma",Font.BOLD,14));
         panel.add(gender);

         JLabel job = new JLabel("Job");
         job.setBounds(416,11,70,19);
         job.setForeground(Color.white);
         job.setFont(new Font("tahoma",Font.BOLD,14));
         panel.add(job);

         JLabel salary = new JLabel("Salary");
         salary.setBounds(563,11,70,19);
         salary.setForeground(Color.white);
         salary.setFont(new Font("tahoma",Font.BOLD,14));
         panel.add(salary);

        JLabel phone = new JLabel("Phone");
        phone.setBounds(616,11,70,19);
        phone.setForeground(Color.white);
        phone.setFont(new Font("tahoma",Font.BOLD,14));
        panel.add(phone);

        JLabel gmail = new JLabel("Gmail");
        gmail.setBounds(786,11,70,19);
        gmail.setForeground(Color.white);
        gmail.setFont(new Font("tahoma",Font.BOLD,14));
        panel.add(gmail);

         JLabel aadhar = new JLabel("Aadhar");
         aadhar.setBounds(896,11,70,19);
         aadhar.setForeground(Color.white);
         aadhar.setFont(new Font("tahoma",Font.BOLD,14));
         panel.add(aadhar);


        setUndecorated(true);
        setLayout(null);
        setSize(1000,600);
        setLocation(430,100);
        setVisible(true);

    }
    public static void main(String[] args) {
        
        new ManagerInfo();
    }
}
