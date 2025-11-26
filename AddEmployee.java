import java.awt.Color;
import java.awt.Font;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JTextField;
import javax.swing.ImageIcon;
import javax.swing.JButton;

public class AddEmployee extends JFrame implements ActionListener{
   
  JButton b1,b2;
  JTextField t1,t2,t3,t4,t5 ,t6;
  JRadioButton r1,r2;
  JComboBox c1;

    AddEmployee(){

        //create a panel
        JPanel p1 = new JPanel();
        p1.setBounds(5,5,790,490);
        p1.setBackground(new Color(3,45,48));
        p1.setLayout(null);
        add(p1);

        // create Labels

        JLabel l1 = new JLabel("NAME");
        l1.setBounds(60,30,150,27);
        l1.setFont(new Font("serif",Font.BOLD,14));
        l1.setForeground(Color.WHITE);
        p1.add(l1);

        t1 = new JTextField();
        t1.setBounds(200,30,150,27);
        t1.setFont(new Font("tahoma",Font.BOLD,14));
        t1.setBackground(new Color(3,45,48));
        t1.setForeground(Color.WHITE);
        p1.add(t1);

        JLabel l2 = new JLabel("AGE");
        l2.setBounds(60,80,150,27);
        l2.setForeground(Color.WHITE);
        l2.setFont(new Font("serif",Font.BOLD,14));
        p1.add(l2);
         
        t2 = new JTextField();
        t2.setBounds(200,80,150,27);
        t2.setBackground(new Color(3,45,48));
        t2.setForeground(Color.WHITE);
        t2.setFont(new Font("tahoma",Font.BOLD,14));
        p1.add(t2);

        JLabel l3 = new JLabel("GENDER");
        l3.setBounds(60,130,150,27);
        l3.setForeground(Color.WHITE);
        l3.setFont(new Font("serif",Font.BOLD,14));
        p1.add(l3);

        // create the radioButton

        r1 = new JRadioButton("MALE");
        r1.setBounds(200,130,70,27);
        r1.setBackground(new Color(3,45,48));
        r1.setForeground(Color.WHITE);
        r1.setFont(new Font("tahoma",Font.BOLD,14));
        p1.add(r1);

        r2= new JRadioButton("FEMALE");
        r2.setBounds(280,130,100,27);
        r2.setBackground(new Color(3,45,48));
        r2.setForeground(Color.WHITE);
        r2.setFont(new Font("tahoma",Font.BOLD,14));
        p1.add(r2);

        JLabel l4 = new JLabel("JOB");
        l4.setBounds(60,180,150,27);
        l4.setForeground(Color.WHITE);
        l4.setFont(new Font("serif",Font.BOLD,14));
        p1.add(l4);

        // create ComboBox 

        c1 = new JComboBox<>(new String[]{"Front Desk","HouesKeeping","Kitchen Staff","Room service","Manager","Accountant"});
        c1.setBounds(200,180,150,27);
        c1.setBackground(new Color(3,45,48));
        c1.setForeground(Color.WHITE);
        c1.setFont(new Font("tahonma",Font.BOLD,14));
        p1.add(c1);

        JLabel l5 = new JLabel("SALARY");
        l5.setBounds(60,230,150,27);
        l5.setForeground(Color.WHITE);
        l5.setFont(new Font("serif",Font.BOLD,14));
        p1.add(l5);

        t3 =  new JTextField();
        t3.setBounds(200,230,150,27);
        t3.setBackground(new Color(3,45,48));
        t3.setForeground(Color.WHITE);
        t3.setFont(new Font("tahoma",Font.BOLD,14));
        p1.add(t3);

        JLabel l6 =  new JLabel("PHONE");
        l6.setBounds(60,280,150,27);
        l6.setForeground(Color.WHITE);
        l6.setFont(new Font("serif",Font.BOLD,14));
        p1.add(l6);

        t4  = new JTextField();
        t4.setBounds(200,280,150,27);
        t4.setBackground(new Color(3,45,48));
        t4.setForeground(Color.WHITE);
        t4.setFont(new Font("tahoma",Font.BOLD,14));
        p1.add(t4);

        JLabel l7 = new JLabel("EMAIL");
        l7.setBounds(60,330,150,27);
        l7.setForeground(Color.WHITE);
        l7.setFont(new Font("serif",Font.BOLD,14));
        p1.add(l7);

        t5 = new JTextField();
        t5.setBounds(200,330,150,27);
        t5.setBackground(new Color(3,45,48));
        t5.setForeground(Color.WHITE);
        t5.setFont(new Font("tahoma",Font.BOLD,14));
        p1.add(t5);

        JLabel l9 =  new JLabel("AADHAR");
        l9.setBounds(60,380,150,27);
        l9.setForeground(Color.WHITE);
        l9.setFont(new Font("serif",Font.BOLD,14));
        p1.add(l9);

        t6  = new JTextField();
        t6.setBounds(200,380,150,27);
        t6.setBackground(new Color(3,45,48));
        t6.setForeground(Color.WHITE);
        t6.setFont(new Font("tahoma",Font.BOLD,14));
        p1.add(t6);



        // Image set
        ImageIcon img = new ImageIcon(ClassLoader.getSystemResource("icon/addemp.png"));
        Image i1 = img.getImage().getScaledInstance(300,300,Image.SCALE_DEFAULT);
        ImageIcon img2 = new ImageIcon(i1);
        JLabel label =  new JLabel(img2);
        label.setBounds(450,100,300,300);
        p1.add(label);

        JLabel l8 = new JLabel("ADD EMPLOYEE DITEAIL");
        l8.setBounds(450,24,445,35);
        l8.setForeground(Color.WHITE);
        l8.setFont(new Font("tahoma",Font.BOLD,22));
        p1.add(l8);
        
        b1 = new JButton("ADD");
        b1.setBounds(60,420,100,27);
        b1.setBackground(Color.BLACK);
        b1.setForeground(Color.WHITE);
        b1.addActionListener(this);
        p1.add(b1);

        b2 = new JButton("BACK");
        b2.setBounds(200,420,100,27);
        b2.setBackground(Color.BLACK);
        b2.setForeground(Color.WHITE);
        b2.addActionListener(this);
        p1.add(b2);
        
        setUndecorated(true);
        setLayout(null);
        setSize(800,500);
        setVisible(true);
        setLocation(60,160);

    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if(e.getSource() == b1){
            
                conn c =new conn();
                String name = t1.getText();
                String age = t2.getText();
                String job = (String)c1.getSelectedItem();
                String salary = t3.getText();
                String phone = t4.getText();
                String email = t5.getText();
                String aadher = t6.getText();
                String gender =  null;
                if(r1.isSelected()){
                    gender = "Male";

                } else {
                    gender = "Female";
                }
                try{
                   
                    final conn cn = new conn();
                    String q ="insert into employee values('"+name+"','"+age+"','"+gender+"','"+job+"','"+salary+"','"+phone+"','"+email+"','"+aadher+"')";
                    cn.stm.executeUpdate(q);
                    JOptionPane.showMessageDialog(null, "Employee Detail is Add");
                      setVisible(false);

                }catch(Exception E){
                    E.printStackTrace();
                }

        } else {
            new admin();
            
        }
    
    }


    public static void main(String[] args) {
        new AddEmployee();
    }



}