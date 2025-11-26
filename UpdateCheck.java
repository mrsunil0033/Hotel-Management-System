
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


public class UpdateCheck extends JFrame{

    public UpdateCheck() {
        

        JPanel panel = new JPanel();
        panel.setBounds(5,5,940,490);
        panel.setBackground(new Color(3,45,48));
        panel.setLayout(null);
        add(panel);

        ImageIcon img = new ImageIcon(ClassLoader.getSystemResource("icon/updated.png"));
        Image img1 = img.getImage().getScaledInstance(300, 300,Image.SCALE_DEFAULT);
        ImageIcon img2 = new ImageIcon(img1);
        JLabel label = new JLabel(img2);
        label.setBounds(500,60,300,300);
        panel.add(label);

        JLabel label1 = new JLabel("Check in Details");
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

        JLabel name = new JLabel("Name :");
        name.setBounds(25,174,97,14);
        name.setFont(new Font("tahoma",Font.PLAIN,14));
        name.setForeground(Color.white);
        panel.add(name);

        JTextField t2 = new JTextField();
        t2.setBounds(248,174,140,20);
        panel.add(t2);

        JLabel check = new JLabel("Check-In :");
        check.setBounds(25,216,97,14);
        check.setFont(new Font("tahoma",Font.PLAIN,14));
        check.setForeground(Color.white);
        panel.add(check);

        JTextField t3 = new JTextField();
        t3.setBounds(248,216,140,20);
        panel.add(t3);

        JLabel amount = new JLabel("Amount Paid (RS) :");
        amount.setBounds(25,261,150,20);
        amount.setFont(new Font("tahoma",Font.PLAIN,14));
        amount.setForeground(Color.white);
        panel.add(amount);

        JTextField t4 = new JTextField();
        t4.setBounds(248,261,140,20);
        panel.add(t4);

        JLabel amountp = new JLabel("Pending Amount (Rs) :");
        amountp.setBounds(25,302,150,20);
        amountp.setFont(new Font("tahoma",Font.PLAIN,14));
        amountp.setForeground(Color.white);
        panel.add(amountp);

        JTextField t5 = new JTextField();
        t5.setBounds(248,302,140,20);
        panel.add(t5);

        JButton update = new JButton("Update");
        update.setBounds(56,378,89,23);
        update.setBackground(Color.BLACK);
        update.setForeground(Color.white);
        panel.add(update);
        update.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e){
                try {
                    conn p = new conn();
                    String q = c.getSelectedItem();
                    String Room = t1.getText();
                    String Name = t2.getText();
                    String ck = t3.getText();
                    String Amount = t4.getText();
//                    String Qu = "update customer set Deposite = '"+Amount+"', Name = '"+Name+"', Room = '"+Room+"'where Number = '"+q+"'" ;
//                    p.stm.executeUpdate(Qu);
                    p.stm.executeUpdate("update customer set Room = '"+Room+"', Name = '"+ Name+"', Check_In_Time = '"+ck+"' , Deposite = '"+Amount+"' where Number = '"+q+"'");
                    JOptionPane.showMessageDialog(null, "Update successfully");
                    setVisible(false);
                    
                } catch (Exception E) {
                    E.printStackTrace();
                }
            }
        });

        JButton back = new JButton("Back");
        back.setBounds(168,378,89,23);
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
        Check.setBounds(281,378,89,23);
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
                                t2.setText(result.getString("Name"));
                                t3.setText(result.getString("Check_In_Time"));
                                t4.setText(result.getString("Deposite"));
                            }
        
                            ResultSet result1 = C.stm.executeQuery("select * from room where room_number = '"+t1.getText()+"'");
        
                            while (result1.next()) { 
                                String price = result1.getString("price");
                                int amountpaid = Integer.parseInt(price) - Integer.parseInt(t4.getText());
                                t5.setText(""+amountpaid);
                        
                    }

                } catch (Exception E) {
                    E.printStackTrace();

                }
            }
        });


        setUndecorated(true);
        setLayout(null);
        setSize(950,500);
        setLocation(400,200);
        setVisible(true);
        
    }

    

    public static void main(String[] args) {
        
        new UpdateCheck();
    }
}