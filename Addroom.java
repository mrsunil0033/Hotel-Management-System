import java.awt.Color;
import java.awt.Font;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;




public class Addroom extends JFrame implements ActionListener {
     
    JTextField t1,t3;
    JComboBox t2,t4,t5;
    JButton b1,b2;
        
     

Addroom()
   {

   
    // panel  create 
    JPanel panel = new JPanel();
    panel.setBounds(3,5,875,490);
    panel.setBackground(new Color(3,45,48));
    panel.setLayout(null);
    add(panel);
      
    // create Labels 

    JLabel l1 = new JLabel("ADD ROOM");
    l1.setBounds(194,10,160,22);
    l1.setFont(new Font("tahoma",Font.BOLD,22));
    l1.setForeground(Color.WHITE);
    panel.add(l1);

    JLabel l2 = new JLabel("Room Number ");
    l2.setBounds(64,70,152,22);
    l2.setFont(new Font("tahoma",Font.BOLD,14));
    l2.setForeground(Color.WHITE);
    panel.add(l2); 

    // create text field
     
    t1 = new JTextField();
    t1.setBounds(200,70,156,20);
    t1.setFont(new Font("tahoma",Font.PLAIN,14));
    t1.setBackground(new Color(16,108,115));
    panel.add(t1);

    JLabel l3 = new JLabel("Availability");  
    l3.setBounds(64,110,152,22);
    l3.setFont(new Font("tahoma",Font.BOLD,14));
    l3.setForeground(Color.WHITE);
    panel.add(l3);

     t2 = new JComboBox<>(new String[] {"Available","occupied"}); // ComboBox for Use Multiple Choices
     t2.setBounds(200,110,156,20);
     t2.setFont(new Font("tahoma",Font.PLAIN,14));
     t2.setBackground(new Color(16,108,115));
     t2.setForeground(Color.WHITE);
     panel.add(t2);

     JLabel l4 = new JLabel("Price");
     l4.setBounds(64,150,152,22);
     l4.setFont(new Font("tahoma",Font.BOLD,14));
     l4.setForeground(Color.WHITE);
     panel.add(l4);
      
     t3 = new JTextField();
     t3.setBounds(200,150,152,20);
     t3.setFont(new Font("tahoma",Font.PLAIN,14));
     t3.setBackground(new Color(16,108,115));
     t3.setForeground(Color.WHITE);
     panel.add(t3);
    
     JLabel l5 = new JLabel("Cleanig Status");
     l5.setBounds(64,190,152,22);
     l5.setFont(new Font("tahoma",Font.BOLD,14));
     l5.setForeground(Color.WHITE);
     panel.add(l5);

     t4 = new JComboBox<>(new String[]{"Cleand","Dirty"});
     t4.setBounds(200,190,152,20);
     t4.setFont(new Font("tahoma",Font.PLAIN,14));
     t4.setBackground(new Color(16,108,115));
     t4.setForeground(Color.WHITE);
     panel.add(t4);

     JLabel l6 = new JLabel("Bed Type");
     l6.setBounds(64,230,156,22);
     l6.setFont(new Font("tahoma",Font.BOLD,14));
     l6.setForeground(Color.WHITE);
     panel.add(l6);

     t5 = new JComboBox<>(new String[]{"Single","Double"});
     t5.setBounds(200,230,152,20);
     t5.setFont(new Font("tahoma",Font.PLAIN,14));
     t5.setBackground(new Color(16,108,115));
     t5.setForeground(Color.WHITE);
     panel.add(t5);

     
     b1 = new JButton("Add"); // create Button
     b1.setBounds(64,321,111,33);
     b1.setBackground(Color.BLACK);
     b1.setForeground(Color.WHITE);
     b1.addActionListener(this);
     panel.add(b1);

     b2 = new JButton("Back");
     b2.setBounds(198,321,111,33);
     b2.setBackground(Color.BLACK);
     b2.setForeground(Color.WHITE);
     b2.addActionListener(this);
     panel.add(b2);

     ImageIcon img = new ImageIcon(ClassLoader.getSystemResource("icon/roomser.png")); // set image of panel
     Image i1 = img.getImage().getScaledInstance(300, 300, Image.SCALE_DEFAULT);
     ImageIcon img1 =new ImageIcon(i1);
     JLabel label =new JLabel(img1);
     label.setBounds(500,60,300,300);
     panel.add(label);

      
     setUndecorated(true); //  by default is false
      setLocation(20,200);
      setLayout(null);
      setSize(885,500);
      setVisible(true);

   }
   @Override
   public void actionPerformed(ActionEvent e) {
     if(e.getSource() == b1){
        try{
            conn c = new conn();
            String rnum =t1.getText();
            String ava = (String) t2.getSelectedItem();
            String price = t3.getText();
            String status = (String) t4.getSelectedItem();
            String type = (String) t5.getSelectedItem();
            String q = "insert into room values('"+rnum+"','"+ava+"','"+price+"','"+status+"','"+type+"')";
            c.stm.executeUpdate(q);

            JOptionPane.showMessageDialog(null, "room Add Successfully ");
              setVisible(false);

        }catch(Exception E){
            E.printStackTrace();
        }
     } else {
        new admin();
        setVisible(false);
     }

   }

    public static void main(String[] args) {
        new Addroom();
    }


   
}

    

