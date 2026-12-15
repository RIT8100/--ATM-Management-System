import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import javax.swing.*;

public class Balance_Enquiry extends JFrame implements ActionListener{
    String pin_number;
    JButton back;

    Balance_Enquiry(String pin_number) {
        
        this.pin_number = pin_number;
        setLayout(null);
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/atm.jpg"));
        Image i2 = i1.getImage().getScaledInstance(900, 900, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(0,0,900,900);
        add(image);


        back = new JButton("BACK");
        back.setBounds(355,520,150,30);
        back.addActionListener(this);
        image.add(back);

        Conn c = new Conn();
        long balance = 0;
        try {
            ResultSet rs = c.s.executeQuery("select * from bank where pin = '"+pin_number+"'");
            while(rs.next()){
                if(rs.getString("type").equals("Deposit")){
                    balance += Long.parseLong(rs.getString("amount"));

                }else if(rs.getString("type").equals("Withdrawl")){
                    balance -= Long.parseLong(rs.getString("amount"));
                }
            }
            }catch(Exception e){
            
                System.out.println(e);
            }

        JLabel text = new JLabel("Your Account balance is Rs: " + balance);
        text.setForeground(Color.white);
        text.setBounds(170,300,400,30);
        image.add(text);


        setSize(900,900);
        setLocation(300,0);
        setUndecorated(true);
        setVisible(true);
    
    }

    public void actionPerformed(ActionEvent ae){
        setVisible(false);
        new Transactions(pin_number).setVisible(true);
    }
    

    
    public static void main(String[] args) {
        new Balance_Enquiry("");
    }

}
