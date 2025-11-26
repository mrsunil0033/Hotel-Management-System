
import java.awt.Choice;
import java.awt.Color;
import java.awt.Font;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;
import java.util.Date;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JTextField;

public class Customer extends JFrame implements ActionListener {

    JComboBox combo;

    JTextField numfield , namefield , countryfield , depositefield;

    JRadioButton r1 , r2;

    Choice c1;

    JLabel date;

    JButton Add , back;

    Customer(){

        JPanel panel = new JPanel();
        panel.setBounds(5,5,840,540);
        panel.setBackground(new Color(3,45,48));
        panel.setLayout(null);
        add(panel);

        ImageIcon img = new ImageIcon(ClassLoader.getSystemResource("icon/customer.png"));
        Image img1 = img.getImage().getScaledInstance(200, 200, Image.SCALE_DEFAULT);
        ImageIcon img2 = new ImageIcon(img1);
        JLabel label = new JLabel(img2);
        label.setBounds(550,150,200,200);
        panel.add(label);        

        JLabel l1 = new JLabel("New Customer Form");
        l1.setBounds(118,11,200,53);
        l1.setFont(new Font("tahoma",Font.BOLD,14));
        l1.setForeground(Color.white);
        panel.add(l1);
       
        JLabel labelId = new JLabel("ID :");
        labelId.setBounds(35,76,200,14);
        labelId.setForeground(Color.white);
        labelId.setFont(new Font("tahoma",Font.BOLD,14));
        panel.add(labelId);

        combo = new JComboBox<>(new String[] {"Passport","Aadhar cart","Voter ID","Driving License"});
        combo.setBounds(271,73,150,25);
        combo.setForeground(Color.white);
        combo.setBackground(new Color(3,45,48));
        combo.setFont(new Font("plain",Font.BOLD,14));
        panel.add(combo);

        JLabel number = new JLabel("Number :");
        number.setBounds(35,111,150,14);
        number.setForeground(Color.white);
        number.setFont(new Font("tahoma",Font.BOLD,14));
        panel.add(number);

        numfield = new JTextField();
        numfield.setBounds(271,111,150,20);
        panel.add(numfield);
        
        JLabel lname = new JLabel("Name :");
        lname.setBounds(35,151,150,14);
        lname.setForeground(Color.white);
        lname.setFont(new Font("tahoma",Font.BOLD,14));
        panel.add(lname);

        namefield = new JTextField();
        namefield.setBounds(271,151,150,20);
        panel.add(namefield);

        JLabel gender = new JLabel("Gender :");
        gender.setBounds(35,191,200,14);
        gender.setForeground(Color.white);
        gender.setFont(new Font("tahoma",Font.BOLD,14));
        panel.add(gender);

        r1 = new JRadioButton("Male");
        r1.setBounds(271,191,80,14);
        r1.setForeground(Color.white);
        r1.setBackground(new Color(3,45,48));
        r1.setFont(new Font("tahoma",Font.BOLD,14));
        panel.add(r1);

        r2 = new JRadioButton("Female");
        r2.setFont(new Font("tahoma",Font.BOLD,14));
        r2.setBackground(new Color(3,45,48));
        r2.setForeground(Color.white);
        r2.setBounds(350,191,80,14);
        panel.add(r2);

        JLabel country = new JLabel("Country :");
        country.setBounds(35,231,200,18);
        country.setForeground(Color.white);
        country.setFont(new Font("tahoma",Font.BOLD,14));
        panel.add(country);

        countryfield = new JTextField();
        countryfield.setBounds(271,231,150,20);
        panel.add(countryfield);

        JLabel lroom = new JLabel("Allocated Room Number :");
        lroom.setBounds(35,274,200,18);
        lroom.setForeground(Color.white);
        lroom.setFont(new Font("tahoma",Font.BOLD,14));
        panel.add(lroom);

        c1 = new Choice();
        try {
         
            conn c = new conn();
            ResultSet result = c.stm.executeQuery("select * from room");
            while(result.next()){
                c1.add(result.getString("room_number"));

            }
            
        } catch (Exception e) {
            e.printStackTrace();
        }
        c1.setBounds(271,274,150,20);
        c1.setFont(new Font("tahoma",Font.BOLD,14));
        c1.setForeground(Color.white);
        c1.setBackground(new Color(3,45,48));
        panel.add(c1);

        JLabel cks = new JLabel("Checked-In :");
        cks.setBounds(35,316,200,14);
        cks.setForeground(Color.white);
        cks.setFont(new Font("tahoma",Font.BOLD,14));
        panel.add(cks);
        
        Date date1 = new Date();

        date = new JLabel(""+date1);
        date.setBounds(271,316,200,14);
        date.setForeground(Color.white);
        date.setFont(new Font("tahoma",Font.BOLD,14));
        panel.add(date);

        JLabel deposite = new JLabel("Deposit :");
        deposite.setBounds(35,359,200,20);
        deposite.setForeground(Color.white);
        deposite.setFont(new Font("tahoma",Font.BOLD,14));
        panel.add(deposite);

        depositefield = new JTextField();
        depositefield.setBounds(271,359,150,20);
        panel.add(depositefield);

        Add = new JButton("ADD");
        Add.setBounds(100,430,120,30);
        Add.setForeground(Color.white);
        Add.setBackground(Color.BLACK);
        Add.addActionListener(this);
        panel.add(Add);

        back = new JButton("BACK");
        back.setBounds(260,430,120,30);
        back.setForeground(Color.white);
        back.setBackground(Color.BLACK);
        back.addActionListener(this);
        panel.add(back);

        

        setUndecorated(true);
        setLayout(null);
        setSize(850,550);
        setVisible(true);
        setLocation(500,150);

    }
     @Override
    public void actionPerformed(ActionEvent e) {

            if(e.getSource() == Add){
                conn cr = new conn();
                String radoiBtn = null;
                if(r1.isSelected()){
                    radoiBtn = "Male";
                }
                 else if (r2.isSelected()) {
                    radoiBtn = "Female";
                    
                 }

                 String s1 = (String)combo.getSelectedItem();
                 String s2 = numfield.getText();
                 String s3 = namefield.getText();
                 String s4 = radoiBtn;
                 String s5 = countryfield.getText();
                 String s6 = c1.getSelectedItem();
                 String s7 = date.getText();
                 String s8 = depositefield.getText();

                 try {
                    String q = "insert into customer values('"+s1+"','"+s2+"','"+s3+"','"+s4+"','"+s5+"','"+s6+"','"+s7+"','"+s8+"')";
                    String q1 = "update room set availability = 'occupied' where room_number = '"+s6+"'";
                    cr.stm.executeUpdate(q);
                    cr.stm.executeUpdate(q1);
                    JOptionPane.showMessageDialog(null,"Add successfuly");
                     
                 } catch (Exception E) {

                    E.printStackTrace();
                 }
            
            
         }else {
            setVisible(false);
         }
       
    }
    


    public static void main(String[] args) {
        
        new Customer();
    }

}
