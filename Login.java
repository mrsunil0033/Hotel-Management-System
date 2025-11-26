import java.awt.Color;
import java.awt.Font;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.*;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPasswordField;
import javax.swing.JTextField;

public  class Login extends JFrame implements ActionListener {
    
    JTextField textField1;
    JPasswordField passwordField1;
    JButton b1,b2;

    Login()
    {    
     super("Users");

        //for(String item : items)


        JLabel label1 = new JLabel("Username");
        label1.setBounds(40, 20, 100, 30);
        label1.setFont(new Font("tahome",Font.BOLD,16));
        label1.setForeground(Color.WHITE);
        add(label1);

        JLabel label2 = new JLabel("password");
        label2.setBounds(40, 70, 100, 30);
        label2.setFont(new Font("tahome",Font.BOLD,16));
        label2.setForeground(Color.WHITE);
        add(label2);
       
           textField1 = new JTextField();
           textField1.setBounds(150,20,150,30);
           textField1.setForeground(Color.WHITE);
           textField1.setFont(new Font("Tahome",Font.PLAIN,15));
           textField1.setBackground(new Color(26,104,110));
           add(textField1);

           passwordField1 = new JPasswordField();
           passwordField1.setBounds(150,70,150,30);
           passwordField1.setForeground(Color.WHITE);
           passwordField1.setBackground(new Color(26,104,110));
           add(passwordField1);

           ImageIcon ImageIcon = new ImageIcon(ClassLoader.getSystemResource("icon/login.gif"));
           Image il = ImageIcon.getImage().getScaledInstance(255, 300, Image.SCALE_DEFAULT);
           JLabel label = new JLabel(ImageIcon);
           label.setBounds(318,-30,255,300);
           add(label);
           //create button of login
           b1 = new JButton("Login");
           b1.setBounds(40,140,120,30);
           b1.setFont(new Font("serif", Font.BOLD,15));
           b1.setBackground(Color.BLACK);
           b1.setForeground(Color.WHITE);
           b1.addActionListener(this);
           add(b1);

           //create button of cancel
           b2 = new JButton("cancel");
           b2.setBounds(180,140,120,30);
           b2.setFont(new Font("serif", Font.BOLD,15));
           b2.setBackground(Color.BLACK);
           b2.setForeground(Color.WHITE);
           b2.addActionListener(this);
           add(b2);

        getContentPane().setBackground(new Color(3,45,48));
        setLayout(null);
        setLocation(400, 270);
        setSize(600, 300);
        setVisible(true);

    }
    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource() == b1) {
            try{
            	   conn ct = new conn();
                   String name = textField1.getText();
                   String pass = new String(passwordField1.getPassword());
                   String q ="SELECT * FROM  users WHERE UserName = '"+name+"' AND Password = '"+pass+"'"; 
                   ResultSet rst = ct.stm.executeQuery(q);
                   if(rst.next()){
                       new Dashboard();
                       setVisible(false);
                   }else {
                       JOptionPane.showMessageDialog(null, "username or password Invalid ");
                   }
                
            
            }catch(Exception E){
                E.printStackTrace();
            }

        }else 
        {
            setVisible(false);
        }
        
    }
    public static void main(String[] args) {
        new Login();
    }
    
}
