
import java.awt.Choice;
import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;
import java.util.Date;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;

public class CheckOut extends JFrame {

    public CheckOut() {
        
        JPanel panel = new JPanel();
        panel.setBounds(5,5,790,390);
        panel.setBackground(new Color(3,45,48));
        panel.setLayout(null);
        add(panel);

        JLabel l1 = new JLabel("Check-Out");
        l1.setBounds(100,20,100,30);
        l1.setForeground(Color.white);
        l1.setFont(new Font("tahoma",Font.PLAIN,20));
        panel.add(l1);

        JLabel id = new JLabel("Customer Id");
        id.setBounds(30,80,150,30);
        id.setForeground(Color.white);
        id.setFont(new Font("tahoma",Font.BOLD,14));
        panel.add(id);

        Choice customer = new Choice();
        customer.setBounds(200,80,150,25);
        panel.add(customer);

        JLabel roomNo = new JLabel("Rooom Number");
        roomNo.setBounds(30,130,150,30);
        roomNo.setForeground(Color.white);
        roomNo.setFont(new Font("tahoma",Font.BOLD,14));
        panel.add(roomNo);

        JLabel labelroomNo = new JLabel();
        labelroomNo.setBounds(200,130,150,30);
        labelroomNo.setForeground(Color.white);
        labelroomNo.setFont(new Font("tahoma",Font.BOLD,14));
        panel.add(labelroomNo);

        JLabel checkintime = new JLabel("Check-in Time");
        checkintime.setBounds(30,180,150,30);
        checkintime.setForeground(Color.white);
        checkintime.setFont(new Font("tahoma",Font.BOLD,14));
        panel.add(checkintime);

        JLabel Labelcheckintime = new JLabel("");
        Labelcheckintime.setBounds(200,180,250,30);
        Labelcheckintime.setForeground(Color.white);
        Labelcheckintime.setFont(new Font("tahoma",Font.BOLD,14));
        panel.add(Labelcheckintime);

        JLabel Checkouttime = new JLabel("Check-out Time");
        Checkouttime.setBounds(30,230,150,30);
        Checkouttime.setForeground(Color.white);
        Checkouttime.setFont(new Font("tahoma",Font.BOLD,14));
        panel.add(Checkouttime);

        Date date = new Date();

        JLabel labelcheckouttime = new JLabel(""+date);
        labelcheckouttime.setBounds(200,230,250,30);
        labelcheckouttime.setForeground(Color.white);
        labelcheckouttime.setFont(new Font("tahoma",Font.BOLD,14));
        panel.add(labelcheckouttime);


        try {
            conn C = new conn();
            ResultSet result = C.stm.executeQuery("select *from customer");
            while(result.next()){
                customer.add(result.getString("Number"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        


        JButton checkout = new JButton("Check-Out");
        checkout.setBounds(30,300,120,30);
        checkout.setBackground(Color.black);
        checkout.setForeground(Color.white);
        panel.add(checkout);
        checkout.addActionListener(new ActionListener() {
            
            @Override
            public void actionPerformed(ActionEvent e){
                try {
                    conn cs = new conn();
                    cs.stm.executeUpdate("delete from customer where Number = '"+customer.getSelectedItem()+"'");
                    cs.stm.executeUpdate("update room set availability = 'Available' where room_number = '"+labelroomNo.getText()+"'");
                    JOptionPane.showMessageDialog(null,"Completed" );
                    
                } catch (Exception E) {
                    E.printStackTrace();
                }
            }
        }); 
        
        JButton back = new JButton("Back");
        back.setBounds(170,300,120,30);
        back.setForeground(Color.white);
        back.setBackground(Color.black);
        panel.add(back);
        back.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e){
                setVisible(false);

            }
        });

        JButton check = new JButton("Check");
        check.setBounds(300,300,120,30);
        check.setBackground(Color.black);
        check.setForeground(Color.white);
        panel.add(check);
        check.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e){
                try {
                    conn cp = new conn();
                    ResultSet result = cp.stm.executeQuery("select * from customer where Number = '"+customer.getSelectedItem()+"'");
                    while(result.next()){
                        labelroomNo.setText(result.getString("Room"));
                        Labelcheckintime.setText(result.getString("Check_In_Time"));
                    }
                    
                } catch (Exception E) {
                    E.printStackTrace();
                }

            }
        });
        
        setUndecorated(true);
        setLayout(null);
        setSize(800,400);
        setLocation(500,210);
        setVisible(true);
    }

    
    public static void main(String[] args) {
        
        new CheckOut();

    }
    
}
