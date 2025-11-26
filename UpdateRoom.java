import java.awt.Choice;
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
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;

public class UpdateRoom extends JFrame {
	
	UpdateRoom(){
		
		
		 JPanel panel = new JPanel();
	        panel.setBounds(5,5,940,440);
	        panel.setBackground(new Color(3,45,48));
	        panel.setLayout(null);
	        add(panel);

	        ImageIcon img = new ImageIcon(ClassLoader.getSystemResource("icon/update.png"));
	        Image img1 = img.getImage().getScaledInstance(300, 300,Image.SCALE_DEFAULT);
	        ImageIcon img2 = new ImageIcon(img1);
	        JLabel label = new JLabel(img2);
	        label.setBounds(500,60,300,300);
	        panel.add(label);

	        JLabel label1 = new JLabel("Update Room Status");
	        label1.setBounds(124,11,222,25);
	        label1.setFont(new Font("tahoma",Font.BOLD,20));
	        label1.setForeground(Color.white);
	        panel.add(label1);

	        JLabel id = new JLabel("ID :");
	        id.setBounds(25,88,46,14);
	        id.setFont(new Font("tahoma",Font.PLAIN,14));
	        id.setForeground(Color.white);
	        panel.add(id);

	        Choice c = new Choice();
	        c.setBounds(248,85,140,20);
	        panel.add(c);
	        
	        try{
	            conn cp = new conn();
	            ResultSet result = cp.stm.executeQuery("select * from customer");
	            while(result.next()){
	                c.add(result.getString("Number"));
	            }

	        }catch(Exception e){
	            e.printStackTrace();
	        }

	        JLabel number = new JLabel("Room Number :");
	        number.setBounds(25,129,107,14);
	        number.setFont(new Font("tahoma",Font.PLAIN,14));
	        number.setForeground(Color.white);
	        panel.add(number);

	        JTextField t1 = new JTextField();
	        t1.setBounds(248,129,140,20);
	        panel.add(t1);

	        JLabel name = new JLabel("Availability :");
	        name.setBounds(25,174,97,14);
	        name.setFont(new Font("tahoma",Font.PLAIN,14));
	        name.setForeground(Color.white);
	        panel.add(name);

	        JTextField t2 = new JTextField();
	        t2.setBounds(248,174,140,20);
	        panel.add(t2);

	        JLabel check = new JLabel("Clean Status :");
	        check.setBounds(25,216,97,14);
	        check.setFont(new Font("tahoma",Font.PLAIN,14));
	        check.setForeground(Color.white);
	        panel.add(check);

	        JTextField t3 = new JTextField();
	        t3.setBounds(248,216,140,20);
	        panel.add(t3);

	     
	        JButton update = new JButton("Update");
	        update.setBounds(120,315,89,23);
	        update.setBackground(Color.BLACK);
	        update.setForeground(Color.white);
	        panel.add(update);
	        update.addActionListener(new ActionListener() {
	            @Override
	            public void actionPerformed(ActionEvent e){
	                try {
	                    conn p = new conn();
	                    String status = t3.getText();
	                    p.stm.executeUpdate("update room set cleanig_status = '"+status+"' where room_number = '"+t1.getText()+"'");
	                    JOptionPane.showMessageDialog(null, "Update successfully");
	                    setVisible(false);
	                    
	                } catch (Exception E) {
	                    E.printStackTrace();
	                }
	            }
	        });

	        JButton back = new JButton("Back");
	        back.setBounds(168,355,89,23);
	        back.setBackground(Color.BLACK);
	        back.setForeground(Color.white);
	        panel.add(back);
	        back.addActionListener(new ActionListener() {
	            @Override
	            public void actionPerformed(ActionEvent e){
	                setVisible(false);
	            }
	            
	        });

	        JButton Check = new JButton("Check");
	        Check.setBounds(60,355,89,23);
	        Check.setBackground(Color.black);
	        Check.setForeground(Color.white);
	        panel.add(Check);
	                Check.addActionListener(new ActionListener() {
	                    @Override
	                    public void actionPerformed(ActionEvent e){
	                        String id = c.getSelectedItem();
	                        String q = "select * from customer where Number = '"+id+"'";
	                        try {
	                            
	                            conn C = new conn();
	                            ResultSet result = C.stm.executeQuery(q);
	        
	                            while(result.next()){
	                                t1.setText(result.getString("Room"));
	        
	                            ResultSet result1 = C.stm.executeQuery("select * from room where room_number = '"+t1.getText()+"'");
	        
	                            while (result1.next()) { 
	                            	t2.setText(result1.getString("availability"));
	                            	t3.setText(result1.getString("cleanig_status"));
	                                                      	                            }
	                                
	                    }

	                } catch (Exception E) {
	                    E.printStackTrace();

	                }
	            }
	        });


	        setUndecorated(true);
	        setLayout(null);
	        setSize(950,450);
	        setLocation(400,200);
	        setVisible(true);

	}
 public static void main(String[] args) {
	 
	 new UpdateRoom();
 }
}
