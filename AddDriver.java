import java.awt.Color;
import java.awt.Font;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;


public class AddDriver extends JFrame implements ActionListener {
    
     JTextField t1 ,t2,t3,t4 ,t5;
     JComboBox c1,c2;
      
     JButton b1,b2;

      
     
         AddDriver()
          {  
            // panel
     
            JPanel p1 = new JPanel();
            p1.setBounds(5,5,790,490);
            p1.setBackground(new Color(3,45,48));
            p1.setLayout(null);
            add(p1);
     
            // label
            JLabel l1 = new JLabel("Add Driver");
            l1.setBounds(194,10,200,22);
            l1.setForeground(Color.WHITE);
            l1.setFont(new Font("tahoma",Font.BOLD,20));
            p1.add(l1);
     
            JLabel l2 = new JLabel("NAME");
            l2.setBounds(64,70,102,22);
            l2.setForeground(Color.WHITE);
            l2.setFont(new Font("tahoma",Font.BOLD,14));
            p1.add(l2);
     
            t1 = new JTextField();
            t1.setBounds(174,70,154,20);
            t1.setBackground(new Color(19,108,115));
            t1.setForeground(Color.WHITE);
            t1.setFont(new Font("tahoma",Font.BOLD,14));
            p1.add(t1);
            
            JLabel l3 = new JLabel("AGE");
            l3.setBounds(64,110,154,22);
            l3.setForeground(Color.WHITE);
            l3.setFont(new Font("tahoma",Font.BOLD,14));
            p1.add(l3);

            t2 = new JTextField();
            t2.setBounds(174,110,154,20);
            t2.setBackground(new Color(19,108,115));
            t2.setForeground(Color.WHITE);
            t2.setFont(new Font("tahoma",Font.BOLD,14));
            p1.add(t2);
           
            JLabel l4 = new JLabel("GENDER");
            l4.setBounds(64,150,154,22);
            l4.setForeground(Color.WHITE);
            l4.setFont(new Font("tahoma",Font.BOLD,14));
            p1.add(l4);

            c1 = new JComboBox<>(new String[]{"Male","Female"});
            c1.setBounds(174,150,154,20);
            c1.setBackground(new Color(19,108,115));
            c1.setForeground(Color.WHITE);
            c1.setFont(new Font("tahoma",Font.BOLD,14));
            p1.add(c1);

            JLabel l5 = new JLabel("CAR COMPANY");
            l5.setBounds(64,190,154,22);
            l5.setForeground(Color.WHITE);
            l5.setFont(new Font("tahoma",Font.BOLD,14));
            p1.add(l5);

            t3 = new JTextField();
            t3.setBounds(174,190,154,20);
            t3.setBackground(new Color(19,108,115));
            t3.setForeground(Color.WHITE);
            t3.setFont(new Font("tahoma",Font.BOLD,14));
            p1.add(t3);

            JLabel l6 = new JLabel("CAR NAME");
            l6.setBounds(64,230,154,22);
            l6.setForeground(Color.WHITE);
            l6.setFont(new Font("tahoma",Font.BOLD,14));
            p1.add(l6);

            t4 = new JTextField();
            t4.setBounds(174,230,154,20);
            t4.setBackground(new Color(19,108,115));
            t4.setForeground(Color.WHITE);
            t4.setFont(new Font("tahoma",Font.BOLD,14));
            p1.add(t4);

            JLabel l7 = new JLabel("AVAILABEL");
            l7.setBounds(64,270,154,22);
            l7.setForeground(Color.WHITE);
            l7.setFont(new Font("tahoma",Font.BOLD,14));
            p1.add(l7);

            c2 = new JComboBox<>(new String[]{"Yes","No"});
            c2.setBounds(174,270,154,20);
            c2.setForeground(Color.WHITE);
            c2.setBackground(new Color(19,108,115));
            c2.setFont(new Font("tahoma",Font.BOLD,14));
            p1.add(c2);

            JLabel l8 = new JLabel("LOCATION");
            l8.setBounds(64,310,154,22);
            l8.setForeground(Color.WHITE);
            l8.setFont(new Font("tahoma",Font.BOLD,14));
            p1.add(l8);

            t5 = new JTextField();
            t5.setBounds(174,310,154,20);
            t5.setForeground(Color.WHITE);
            t5.setBackground(new Color(19,108,115));
            t5.setFont(new Font("tahoma",Font.BOLD,14));
            p1.add(t5);
         
            b1 = new JButton("ADD");
            b1.setBounds(64,380,111,35);
            b1.setBackground(Color.BLACK);
            b1.setForeground(Color.WHITE);
            b1.addActionListener(this);
            p1.add(b1);

            b2 = new JButton("BACK");
            b2.setBounds(198,380,111,35);
            b2.setBackground(Color.BLACK);
            b2.setForeground(Color.WHITE);
            b2.addActionListener(this);
            p1.add(b2);

            // image
            ImageIcon img = new ImageIcon(ClassLoader.getSystemResource("icon/license.png"));
            Image i1 = img.getImage().getScaledInstance(300, 300, Image.SCALE_DEFAULT);
            ImageIcon img2 = new ImageIcon(i1);
            JLabel label = new JLabel(img2);
            label.setBounds(420,50,300,300);
            p1.add(label);
        setUndecorated(true);
        setLocation(20,200);  
        setLayout(null);
        setSize(800,500);
        setVisible(true);
        
     }
     @Override
     public void actionPerformed(ActionEvent e){
        if(e.getSource()==b1){

            try {
                conn cp = new conn();
                String name = t1.getText();
                String age = t2.getText();
                String gender = (String) c1.getSelectedItem();
                String carcp = t3.getText();
                String carn = t4.getText();
                String ava = (String) c2.getSelectedItem();
                String loc = t5.getText();
                String q = "insert into driver values('"+name+"','"+age+"','"+gender+"','"+carcp+"','"+carn+"','"+ava+"','"+loc+"')";
                cp.stm.executeUpdate(q);

                JOptionPane.showMessageDialog(null,"Driver Detail is Add");
                setVisible(false);

            } catch (Exception E) {
                E.printStackTrace();
            }
               
        }else
        new admin();
        setVisible(false);

     }

    public static void main(String[] args) {
        new AddDriver();
    }
}