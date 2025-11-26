
import java.awt.Choice;
import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.naming.spi.DirStateFactory;

import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTable;

import net.proteanit.sql.DbUtils;

import net.proteanit.sql.DbUtils;

public class SearchRoom extends JFrame implements ActionListener {

    JCheckBox check;

    Choice choice;

    JTable tabel;

    JButton add,back;

    public SearchRoom() {
       

        JPanel panel = new JPanel();
        panel.setBounds(5,5,690,490);
        panel.setBackground(new Color(3,45,48));
        panel.setLayout(null);
        add(panel);

        JLabel lname = new JLabel("Search For Room");
        lname.setBounds(250,11,180,31);
        lname.setForeground(Color.white);
        lname.setFont(new Font("tahoma",Font.BOLD,20));
        panel.add(lname);

        check = new JCheckBox("Only Display Available");
        check.setBounds(400,69,205,23);
        check.setForeground(Color.white);
        check.setBackground(new Color(3,45,48));
        panel.add(check);

        choice = new Choice();
        choice.add("Single");
        choice.add("Double");
        choice.setBounds(172,70,120,20);
        panel.add(choice);

        tabel = new JTable();
        tabel.setBounds(0,187,700,150);
        tabel.setBackground(new Color(3,45,48));
        tabel.setForeground(Color.white);
        panel.add(tabel);

        try {

            conn  cp = new conn();
            String q = "Select *from room";
            ResultSet result = cp.stm.executeQuery(q);
            tabel.setModel(DbUtils.resultSetToTableModel(result));
            
        } catch (Exception e) {

            e.printStackTrace();
        }

        JLabel bt = new JLabel("Room Bed Type:");
        bt.setBounds(50,73,120,20);
        bt.setForeground(Color.white);
        bt.setFont(new Font("tahoma",Font.BOLD,14));
        panel.add(bt);

        JLabel rn = new JLabel("Room Number");
        rn.setBounds(23,162,150,25);
        rn.setForeground(Color.white);
        rn.setFont(new Font("tahoma",Font.BOLD,14));
        panel.add(rn);

        JLabel availabel = new JLabel("Availability");
        availabel.setBounds(175,162,150,25);
        availabel.setForeground(Color.white);
        availabel.setFont(new Font("tahoma",Font.BOLD,14));
        panel.add(availabel);

        JLabel clean = new JLabel("Clean Status");
        clean.setBounds(306,162,150,25);
        clean.setForeground(Color.white);
        clean.setFont(new Font("tahoma",Font.BOLD,14));
        panel.add(clean);

        JLabel price = new JLabel("Price");
        price.setBounds(458,162,150,25);
        price.setForeground(Color.white);
        price.setFont(new Font("tahoma",Font.BOLD,14));
        panel.add(price);

        JLabel rbt = new JLabel("Bed Type");
        rbt.setBounds(580,162,150,25);
        rbt.setForeground(Color.white);
        rbt.setFont(new Font("tahoma",Font.BOLD,14));
        panel.add(rbt);

        add = new JButton("Search");
        add.setBounds(200,400,120,30);
        add.setForeground(Color.white);
        add.setBackground(Color.BLACK);
        panel.add(add);
        add.addActionListener(this);
        
        back = new JButton("BACK");
        back.setBounds(380,400,120,30);
        back.setForeground(Color.white);
        back.setBackground(Color.BLACK);
        panel.add(back);
        back.addActionListener(this);

        setUndecorated(true);
        setLayout(null);
        setLocation(500,200);
        setSize(700,500);
        setVisible(true);
    }
       
        @Override
    public void actionPerformed(ActionEvent e) {

        if(e.getSource() == add){
            
            String Q = "Select * from room where bed_type = '"+choice.getSelectedItem()+"'";
            String Q1 = "Select * from room where availability = 'Available' and  bed_type = '"+choice.getSelectedItem()+"'"; 

            try {
                conn c = new conn();

                ResultSet result1 = c.stm.executeQuery(Q);
                tabel.setModel(DbUtils.resultSetToTableModel(result1));
                if(check.isSelected()){
                    ResultSet result2 = c.stm.executeQuery(Q1);
                    tabel.setModel(DbUtils.resultSetToTableModel(result2));
                }

            } catch (SQLException e1) {
                e1.printStackTrace();
            }


        } else{
            setVisible(false);
        }
        
    }
    
    

    public static void main(String[] args) {
        
        new SearchRoom();
    }


}
