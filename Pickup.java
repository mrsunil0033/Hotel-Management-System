
import java.awt.Choice;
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

import com.mysql.cj.protocol.Resultset;

import net.proteanit.sql.DbUtils;

public class Pickup extends JFrame {

    Pickup(){
        
        
        JPanel panel = new JPanel();
        panel.setBounds(5,5,790,590);
        panel.setBackground(new Color(3,45,48));
        panel.setLayout(null);
        add(panel);

        JLabel pus = new JLabel("Pick Up Service");
        pus.setBounds(90,11,160,25);
        pus.setForeground(Color.white);
        pus.setFont(new Font("tahoma",Font.BOLD,20));
        panel.add(pus);

        JLabel toc = new JLabel("Type Of Car ");
        toc.setBounds(32,97,89,20);
        toc.setForeground(Color.white);
        toc.setFont(new Font("tahoma",Font.PLAIN,14));
        panel.add(toc);

        Choice c = new Choice();
        c.setBounds(123,94,150,25);
        panel.add(c);

        try {
            conn cp = new conn();
            ResultSet result = cp.stm.executeQuery("Select * from driver");
            while(result.next()){
                c.add(result.getString("Car_Name"));
            }
            
        } catch (Exception e) {
            e.printStackTrace();
        }

        JTable table = new JTable();
        table.setBounds(10,233,800,250);
        table.setBackground(new Color(3,45,48));
        table.setForeground(Color.white);
        panel.add(table);

        try {
            conn sk = new conn();
            String q = "Select * from driver";
            ResultSet result = sk.stm.executeQuery(q);
            table.setModel(DbUtils.resultSetToTableModel(result));

            
        } catch (Exception e) {
            e.printStackTrace();
        }

        JLabel name = new JLabel("Name");
        name.setBounds(24,208,46,14);
        name.setForeground(Color.white);
        panel.add(name);

        JLabel age = new JLabel("Age");
        age.setBounds(165,208,46,14);
        age.setForeground(Color.white);
        panel.add(age);

        JLabel gender = new JLabel("Gender");
        gender.setBounds(264,208,46,14);
        gender.setForeground(Color.white);
        panel.add(gender);

        JLabel company = new JLabel("Company");
        company.setBounds(366,208,100,14);
        company.setForeground(Color.white);
        panel.add(company);

        JLabel carname = new JLabel("Car Name");
        carname.setBounds(486,208,100,14);
        carname.setForeground(Color.white);
        panel.add(carname);

        JLabel available = new JLabel("Available");
        available.setBounds(600,208,100,14);
        available.setForeground(Color.white);
        panel.add(available);

        JLabel location = new JLabel("Location");
        location.setBounds(700,208,100,14);
        location.setForeground(Color.white);
        panel.add(location);

        JButton display = new JButton("Display");
        display.setBounds(200,500,120,30);
        display.setForeground(Color.white);
        display.setBackground(Color.BLACK);
        panel.add(display);
        display.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e){
                String Q ="select * from driver where Car_Name = '"+c.getSelectedItem()+"'";
                try {
                    conn sk = new conn();
                    ResultSet result = sk.stm.executeQuery(Q);
                    table.setModel(DbUtils.resultSetToTableModel(result));
                    
                } catch (Exception E) {
                    E.printStackTrace();
                }
            }
            
        });

        JButton Back = new JButton("Back");
        Back.setBounds(420,500,120,30);
        Back.setForeground(Color.white);
        Back.setBackground(Color.BLACK);
        panel.add(Back);
        Back.addActionListener(new ActionListener() {


            @Override
            public void actionPerformed(ActionEvent e) {
                setVisible(false);

            }
        });

         
        setUndecorated(true);
        setLayout(null);
        setSize(800,600);
        setLocation(500,100);
        setVisible(true);

    }
    public static void main(String[] args) {
        new Pickup();
    }
    
}
