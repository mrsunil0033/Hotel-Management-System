import java.awt.Color;
import java.awt.Font;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;

public class Dashboard extends JFrame implements ActionListener{
    JButton rec,add;
    Dashboard()
    {
        super("HOTEL MANAGEMENT SYSTEM");
       
        // reception button code

       rec = new JButton("RECEPTION");
       rec.setBounds(425, 510, 140, 30);
       rec.setFont(new Font("Tahoma",Font.BOLD,15));
       rec.setBackground(new Color(255,98,0));
       rec.setForeground(Color.WHITE);
       rec.addActionListener(this);
       add(rec);

       // admin buttopn cod 
    
       add = new JButton("ADMIN");
       add.setBounds(880, 510, 140, 30);
       add.setFont(new Font("Tahoma",Font.BOLD,15));
       add.setBackground(new Color(225,98,0));
       add.setForeground(Color.WHITE);
       add.addActionListener(this);
       add(add);

       // for boss imagae set 

       ImageIcon image3 = new ImageIcon(ClassLoader.getSystemResource("icon/boss.png"));
       Image i11 = image3.getImage().getScaledInstance(200,195,Image.SCALE_DEFAULT);
       JLabel label4 = new JLabel(image3);
       ImageIcon image4 = new ImageIcon(i11);
       JLabel label3 = new JLabel(image4);
       label3.setBounds(850, 300, 200, 195);
       add(label3);

       // for reception image set
       
       ImageIcon image5 = new ImageIcon(ClassLoader.getSystemResource("icon/Reception.png"));
       Image i111 = image5.getImage().getScaledInstance(200,195,Image.SCALE_DEFAULT);
       JLabel label5 = new JLabel(image5);
       ImageIcon image6 = new ImageIcon(i111);
       JLabel label6 = new JLabel(image6);
       label6.setBounds(400, 300, 200, 195);
       add(label6);

       // for background image set

       ImageIcon image = new ImageIcon(ClassLoader.getSystemResource("icon/Dashboard.gif"));
       Image i1 = image.getImage().getScaledInstance(1730,825,Image.SCALE_DEFAULT);
       JLabel label = new JLabel(image);
       ImageIcon image1 = new ImageIcon(i1);
       JLabel label2 = new JLabel(image1);
       label2.setBounds(0, 0, 1730, 825);
       add(label2);


       setSize(1730, 825);
       setVisible(true);
    }
 @Override
 public void actionPerformed(ActionEvent e) {
     
    try{
        if(e.getSource() == rec) {
            new Reception();
    
        } else if(e.getSource() == add) {
            new Login2();
            setVisible(false);
            
        }


    }catch(Exception E){
        E.printStackTrace();
    }


   }
    public static void main(String[] args) {
        new Dashboard();
    }
    
}
