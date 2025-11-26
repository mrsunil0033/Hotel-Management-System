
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

public class Department extends JFrame {

    public Department() {


        JPanel panel = new JPanel();
        panel.setBounds(5,5,690,490);
        panel.setBackground(new Color(3,45,48));
        panel.setLayout(null);
        add(panel);

        JTable t = new JTable();
        t.setBounds(0,40,700,350);
        t.setBackground(new Color(3,45,48));
        t.setForeground(Color.WHITE);
        panel.add(t);

        try {
              
            conn s = new conn();
            String q = "select *from department";
            ResultSet result = s.stm.executeQuery(q);
            t.setModel(DbUtils.resultSetToTableModel(result));

        } catch (Exception e) {
            e.printStackTrace();
        }

         JButton back = new JButton("Back");
         back.setBounds(400,410,120,30);
         back.setBackground(Color.BLACK);
         back.setForeground(Color.WHITE);
         panel.add(back);
         back.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e){
                setVisible(false);
            }
            
         });

         JLabel label = new JLabel("Department");
         label.setBounds(145,11,105,20);
         label.setForeground(Color.white);
         label.setFont(new Font("tahoma",Font.BOLD,14));
         panel.add(label);

         JLabel label2 = new JLabel("Budget");
         label2.setBounds(431,11,105,20);
         label2.setForeground(Color.WHITE);
         label2.setFont(new Font("tahoma",Font.BOLD,14));
         panel.add(label2);
         

        setUndecorated(true);       
        setLocation(550,150);
        setLayout(null);
        setSize(700,500);
        setVisible(true);

    }
    public static void main(String[] args) {
        new Department();
    }
    
}
