
import java.awt.Color;
import java.awt.Font;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;

public class admin extends JFrame implements ActionListener{
  JButton emp,ar,ad,logout,back;
  admin(){

    // Butoons code 
      emp = new JButton("ADD EMPLOYEE");
      emp.setBounds(250, 230, 200, 30);
      emp.setBackground(Color.WHITE);
      emp.setForeground(Color.BLACK);
      emp.setFont(new Font("tahoma",Font.BOLD,15));
      emp.addActionListener(this);
      add(emp); 

      ar = new JButton("ADD ROOM");
      ar.setBounds(250,380,200,30);
      ar.setBackground(Color.WHITE);
      ar.setForeground(Color.BLACK);
      ar.setFont(new Font("tahoma",Font.BOLD,15));
      ar.addActionListener(this);
      add(ar);

      ad = new JButton("ADD DRIVER");
      ad.setBounds(250,530,200,30);
      ad.setBackground(Color.WHITE);
      ad.setForeground(Color.BLACK);
      ad.setFont(new Font("tahoma",Font.BOLD,15));
      ad.addActionListener(this);
      add(ad);

      logout = new JButton("LOGOUT");
      logout.setBounds(10,730,95,30);
      logout.setBackground(Color.BLACK);
      logout.setForeground(Color.WHITE);
      logout.setFont(new Font("tahoma",Font.BOLD,15));
      logout.addActionListener(this);
      add(logout);

      back = new JButton("BACK");
      back.setBounds(110,730,95,30);
      back.setBackground(Color.BLACK);
      back.setForeground(Color.WHITE);
      back.setFont(new Font("tahoma",Font.BOLD,15));
      back.addActionListener(this);
      add(back);

      // set images of Button

      ImageIcon img = new ImageIcon(ClassLoader.getSystemResource("icon/employees.png"));
      Image i1 = img.getImage().getScaledInstance(120,120,Image.SCALE_DEFAULT);
      ImageIcon img2 = new ImageIcon(i1);
      JLabel label = new JLabel(img2);
      label.setBounds(80,180,120,120);
      add(label);

      ImageIcon img3 = new ImageIcon(ClassLoader.getSystemResource("icon/room.png"));
      Image i2 = img3.getImage().getScaledInstance(120,120, Image.SCALE_DEFAULT);
      ImageIcon img4 = new ImageIcon(i2);
      JLabel label2 = new JLabel(img4);
      label2.setBounds(80,340,120,120);
      add(label2);

      ImageIcon img5 = new ImageIcon(ClassLoader.getSystemResource("icon/driver.png"));
      Image i3 = img5.getImage().getScaledInstance(120,120, Image.SCALE_DEFAULT);
      ImageIcon img6 = new ImageIcon(i3);
      JLabel label3 = new JLabel(img6);
      label3.setBounds(80,480,120,120);
      add(label3);

      ImageIcon img7 = new ImageIcon(ClassLoader.getSystemResource("icon/login.gif"));
      Image i4 = img7.getImage().getScaledInstance(400, 400, Image.SCALE_DEFAULT);
      ImageIcon img8 = new ImageIcon(i4);
      JLabel label4 = new JLabel(img8);
      label4.setBounds(1000, 250, 400, 400);
      add(label4);
    

    getContentPane().setBackground(new Color(3,45,48));
    setLayout(null);
    setSize(1730,825);
    setVisible(true);
  }

  @Override
  public void actionPerformed(ActionEvent e) {
    try{
     if(e.getSource() == emp){
      
      new AddEmployee();

     } else if(e.getSource() == ar) {
      new Addroom();
      

     } else if(e.getSource() == ad) {
      new AddDriver();

     } else if(e.getSource() == logout) {
       System.exit(007);

     } else if(e.getSource() == back) {
        
      new Dashboard();
      setVisible(false);

     }

    }catch(Exception E){
      E.printStackTrace();
    }
  }
    
  public static void main(String[] args) {
    new admin();
  }
 
}
