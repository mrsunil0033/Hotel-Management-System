import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;


public class Reception extends JFrame {

    Reception(){
        super("HOTEL MANAGEMENT SYSTEM");
     
  // for panel create 

    JPanel panel = new JPanel();
    panel.setLayout(null);
    panel.setBounds(280, 5, 1230, 820);
    panel.setBackground(new Color(3,45,48));
    add(panel);

    JPanel panel2 = new JPanel();
    panel2.setLayout(null);
    panel2.setBounds(5,5,270,820);
    panel2.setBackground(new Color(3,45,48));
    add(panel2);

    // set image for panel1

    ImageIcon img = new ImageIcon(ClassLoader.getSystemResource("icon/cccc.gif"));
    Image i1 = img.getImage().getScaledInstance(800, 800, Image.SCALE_DEFAULT);
    ImageIcon img2 = new ImageIcon(i1);
    JLabel label = new JLabel(img2);
    label.setBounds(300,20,800,800);
    panel.add(label);

    // second penal set image

     ImageIcon img3 = new ImageIcon(ClassLoader.getSystemResource("icon/login.gif"));
     Image i2 = img3.getImage().getScaledInstance(250,250, Image.SCALE_DEFAULT);
     ImageIcon img4 = new ImageIcon(i2);
     JLabel label2 = new JLabel(img4);
     label2.setBounds(5,530,250,250);
     panel2.add(label2); 

     // create buttons for new way 

     JButton ncf =  new JButton("New Customer Form");
     ncf.setBounds(30,30,210,30);
     ncf.setBackground(Color.BLACK);
     ncf.setForeground(Color.WHITE);
     panel2.add(ncf);
      ncf.addActionListener(new ActionListener() {
        @Override
        public void actionPerformed(ActionEvent e) {
            try{
              
              new Customer();

            } catch(Exception E) {
                E.printStackTrace();
    
            }

        }
        
        
      });
       
      JButton room = new JButton("Room");
      room.setBounds(30,70,210,30);
      room.setBackground(Color.BLACK);
      room.setForeground(Color.WHITE);
      panel2.add(room);
      room.addActionListener(new ActionListener() {
        @Override
        public void actionPerformed(ActionEvent e)  {
            try{
               new rom();

            }catch(Exception E){
                E.printStackTrace();
            }

        }
      });

      JButton dep = new JButton("Depantment");
      dep.setBounds(30,110,210,30);
      dep.setBackground(Color.BLACK);
      dep.setForeground(Color.WHITE);
      panel2.add(dep);
      dep.addActionListener(new ActionListener() {
        @Override
        public void actionPerformed(ActionEvent e){
            try {
                
              new Department();

            } catch (Exception E) {
               E.printStackTrace();
            }
        }
      });
        
      JButton ali = new JButton("All Employees info");
      ali.setBounds(30,150,210,30);
      ali.setBackground(Color.BLACK);
      ali.setForeground(Color.WHITE);
      panel2.add(ali);
      ali.addActionListener(new ActionListener() {
        @Override
        public void actionPerformed(ActionEvent e){
            try {
                
              new Employee();  

            } catch (Exception E) {
               E.printStackTrace();
            }
        }
      });
        
      JButton ci = new JButton("Customer info");
      ci.setBounds(30,190,210,30);
      ci.setBackground(Color.BLACK);
      ci.setForeground(Color.WHITE);
      panel2.add(ci);
      ci.addActionListener(new ActionListener() {
        @Override
        public void actionPerformed(ActionEvent e){
            try {
                
              new CustomerInfo();
                
            } catch (Exception E) {
               E.printStackTrace();
            }
        }
      });

      JButton mi = new JButton("Manager Info");
      mi.setBounds(30,230,210,30);
      mi.setBackground(Color.BLACK);
      mi.setForeground(Color.WHITE);
      panel2.add(mi);
      mi.addActionListener(new ActionListener() {
        @Override
        public void actionPerformed(ActionEvent e){
            try {
                
              new ManagerInfo();
                
            } catch (Exception E) {
               E.printStackTrace();
            }
        }
      });

      JButton co = new JButton("Check out");
      co.setBounds(30,270,210,30);
      co.setBackground(Color.BLACK);
      co.setForeground(Color.WHITE);
      panel2.add(co);
      co.addActionListener(new ActionListener() {
        @Override
        public void actionPerformed(ActionEvent e){
            try {
                
              new CheckOut();
                
            } catch (Exception E) {
               E.printStackTrace();
            }
        }
      });

      JButton upc = new JButton("Update Check-in Details");
      upc.setBounds(30,310,210,30);
      upc.setBackground(Color.BLACK);
      upc.setForeground(Color.WHITE);
      panel2.add(upc);
      upc.addActionListener(new ActionListener() {
        @Override
        public void actionPerformed(ActionEvent e){
            try {
                
                new UpdateCheck();
            } catch (Exception E) {
               E.printStackTrace();
            }
        }
      });
       
      JButton urs = new JButton("Update Room status");
      urs.setBounds(30,350,210,30);
      urs.setBackground(Color.BLACK);
      urs.setForeground(Color.WHITE);
      panel2.add(urs);
      urs.addActionListener(new ActionListener() {
        @Override
        public void actionPerformed(ActionEvent e){
            try {
                
              new UpdateRoom();
                
            } catch (Exception E) {
               E.printStackTrace();
            }
        }
      });

      JButton puc = new JButton("Pick Up Services");
      puc.setBounds(30,390,210,30);
      puc.setBackground(Color.BLACK);
      puc.setForeground(Color.WHITE);
      panel2.add(puc);
      puc.addActionListener(new ActionListener() {
        @Override
        public void actionPerformed(ActionEvent e){
            try {
                
              new Pickup();
                
            } catch (Exception E) {
               E.printStackTrace();
            }
        }
      });

      JButton sr = new JButton("Search Room");
      sr.setBounds(30,430,210,30);
      sr.setBackground(Color.BLACK);
      sr.setForeground(Color.WHITE);
      panel2.add(sr);
      sr.addActionListener(new ActionListener() {
        @Override
        public void actionPerformed(ActionEvent e){
            try {
                
              new SearchRoom();
                
            } catch (Exception E) {
               E.printStackTrace();
            }
        }
      });
       
      
      JButton log = new JButton("LOGOUT");
      log.setBounds(30,470,100,28);
      log.setBackground(Color.BLACK);
      log.setForeground(Color.WHITE);
      panel2.add(log);
      log.addActionListener(new ActionListener() {
        @Override
        public void actionPerformed(ActionEvent e){
            try {
                System.exit(007);
                
            } catch (Exception E) {
               E.printStackTrace();
            }
        }
      });

      
      JButton bk = new JButton("BACK");
      bk.setBounds(150,470,100,28);
      bk.setBackground(Color.BLACK);
      bk.setForeground(Color.WHITE);
      panel2.add(bk);
      bk.addActionListener(new ActionListener() {
        @Override
        public void actionPerformed(ActionEvent e){
            try {
                new Dashboard();
                
            } catch (Exception E) {
               E.printStackTrace();
            }
        }
      });


       
     getContentPane().setBackground(Color.WHITE);
     setLayout(null);
     setSize(1730, 825);
     setVisible(true);

    }

    public static void main(String[] args) {
        new Reception();
    }
}
