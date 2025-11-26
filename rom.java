
import java.awt.Color;
import java.awt.Font;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTable;

import net.proteanit.sql.DbUtils;
public class rom extends JFrame {
    JTable table;
    JButton back;

    rom(){
        
        JPanel panel = new JPanel();
        panel.setBounds(5,5,890,590);
        panel.setBackground(new Color(3,45,48));
        panel.setLayout(null);
        add(panel);


        ImageIcon img = new ImageIcon(ClassLoader.getSystemResource("icon/roomm.png"));
        Image img1 = img.getImage().getScaledInstance(200,200,Image.SCALE_DEFAULT);
        ImageIcon img2 = new ImageIcon(img1);
        JLabel label =  new JLabel(img2);
        label.setBounds(600,200,200,200);
        panel.add(label);

        // create table 
        table =  new JTable();
        table.setBounds(10,40,500,400);
        table.setBackground(new Color(3,45,48));
        table.setForeground(Color.WHITE);
        panel.add(table);

        try {
            conn sk = new conn();
            String RoomInfo = "Select * from room ";
            ResultSet result = sk.stm.executeQuery(RoomInfo);
            table.setModel(DbUtils.resultSetToTableModel(result));
        
            

            
        } catch (Exception e) {
            e.printStackTrace();
        }
       
        back = new JButton("Back");
        back.setBounds(200,500,120,30);
        back.setBackground(Color.black);
        back.setForeground(Color.white);
        panel.add(back);
        back.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {
                setVisible(false);

            }
        
            
        });

        JLabel Room = new JLabel("Room No.");
        Room.setBounds(12,15,80,19);
        Room.setForeground(Color.WHITE);
        Room.setFont(new Font("tahoma",Font.BOLD,14));
        panel.add(Room);

        JLabel availability =  new JLabel("Availability");
        availability.setBounds(119,15,80,19);
        availability.setForeground(Color.WHITE);
        availability.setFont(new Font("tahoma",Font.BOLD,14));
        panel.add(availability);

        JLabel clean = new JLabel("Price");
        clean.setBounds(230,15,80,19);
        clean.setForeground(Color.WHITE);
        clean.setFont(new Font("tahoma",Font.BOLD,14));
        panel.add(clean);

        JLabel price = new JLabel("Clean Status");
        price.setBounds(300,15,150,19);
        price.setForeground(Color.WHITE);
        price.setFont(new Font("tahoma",Font.BOLD,14));
        panel.add(price);

        JLabel bed = new JLabel("Bed Type");
        bed.setBounds(417,15,80,19);
        bed.setForeground(Color.WHITE);
        bed.setFont(new Font("tahoma",Font.BOLD,14));
        panel.add(bed);




        setUndecorated(true);
        setLayout(null);
        setLocation(500,100);
        setSize(900,600);
        setVisible(true);


    }
    public static void main(String[] args) {
        new rom();
    }
    
}
