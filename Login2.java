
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
import javax.swing.JPasswordField;
import javax.swing.JTextField;


public class Login2 extends JFrame implements ActionListener {

  JTextField t1;
  JPasswordField t2;
  JButton b1,b2;
  
    
      Login2(){
  
         super("ADMIN");
  
           
          JLabel l1 = new JLabel("ADMIN_NAME");
          l1.setBounds(40,20,190,30);
          l1.setFont(new Font("tahoma",Font.BOLD,15));
          l1.setForeground(Color.WHITE);
          add(l1);
  
          t1 = new JTextField();
          t1.setBounds(174,20,150,30);
          t1.setBackground(new Color(26,104,110));
          t1.setForeground(Color.WHITE);
          t1.setFont(new Font("tahoma",Font.BOLD,14));
          add(t1);
           
          JLabel l2 = new JLabel("PASSWORD");
          l2.setBounds(40,70,150,30);
          l2.setFont(new Font("tahoma",Font.BOLD,15));
          l2.setForeground(Color.WHITE);
          add(l2);
  
          t2 = new JPasswordField();
          t2.setBounds(174,70,150,30);
          t2.setBackground(new Color(26,104,110));
          t2.setForeground(Color.WHITE);
          t2.setFont(new Font("tahoma",Font.BOLD,14));
          add(t2);
  
          ImageIcon img = new ImageIcon(ClassLoader.getSystemResource("icon/login.gif"));
          Image i1 = img.getImage().getScaledInstance(255, 300, Image.SCALE_DEFAULT);
          ImageIcon img2 = new ImageIcon(i1);
          JLabel label = new JLabel(img2);
          label.setBounds(318,-30,255,300);
          add(label);
          
        b1 =new JButton("LOGIN");
        b1.setBounds(40,140,120,30);
        b1.setFont(new Font("serif", Font.BOLD,15));
        b1.setBackground(Color.BLACK);
        b1.setForeground(Color.WHITE);
        b1.addActionListener(this);
        add(b1);


        b2 = new JButton("CANCEL");
        b2.setBounds(180,140,120,30);
        b2.setFont(new Font("serif", Font.BOLD,15));
        b2.setBackground(Color.BLACK);
        b2.setForeground(Color.WHITE);
        b2.addActionListener(this);
        add(b2);


        
        getContentPane().setBackground(new Color(3,45,48));
        setLocation(400,270);
        setLayout(null);
        setSize(600,300);
        setVisible(true);
      
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource()==b1){
            try {
                conn ct = new conn();
                String name = t1.getText();
                String pass = new String(t2.getPassword());
                String q ="SELECT * FROM  adlogin WHERE Admin_Name = '"+name+"' AND Password = '"+pass+"'"; 
                ResultSet rst = ct.stm.executeQuery(q);
                if(rst.next()){
                    new admin();
                    setVisible(false);
                }else {
                    JOptionPane.showMessageDialog(null, "Admin_Name or Password invalid ");
                }
                
            } catch (Exception E) {
                E.printStackTrace();
            }
        } else
        {
            new Dashboard();
            setVisible(false);
        }
    }
    
  
    


    public static void main(String[] args) {
        new Login2();
    }





}
