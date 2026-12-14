
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class Pin_Change extends JFrame implements ActionListener{

    JPasswordField pin, Re_pin;
    JButton change,back;
    String pin_number;

    Pin_Change(String pin_number){
        this.pin_number = pin_number;
        setLayout(null);
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/atm.jpg"));
        Image i2 = i1.getImage().getScaledInstance(900, 900, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(0,0,900,900);
        add(image);


        JLabel text = new JLabel("CHANGE YOUR PIN");
        text.setForeground(Color.white);
        text.setFont(new Font("System",Font.BOLD,16));
        text.setBounds(250,280,500,35);
        image.add(text);

        JLabel pinText = new JLabel("NEW PIN");
        pinText.setForeground(Color.white);
        pinText.setFont(new Font("System",Font.BOLD,16));
        pinText.setBounds(165,320,185,25);
        image.add(pinText);

        pin = new JPasswordField();
        pin.setFont(new Font("Raleway",Font.BOLD,25));
        pin.setBounds(330,320,180,25);
        image.add(pin);

        JLabel rePinText = new JLabel("Re-Enter NEW PIN");
        rePinText.setForeground(Color.white);
        rePinText.setFont(new Font("System",Font.BOLD,16));
        rePinText.setBounds(165,360,185,25);
        image.add(rePinText);

        Re_pin = new JPasswordField();
        Re_pin.setFont(new Font("Raleway",Font.BOLD,25));
        Re_pin.setBounds(330,360,180,25);
        image.add(Re_pin);

        change = new JButton("CHANGE");
        change.setBounds(355,445,150,30);
        change.addActionListener(this);
        image.add(change);

        back = new JButton("BACK");
        back.setBounds(355,490,150,30);
        back.addActionListener(this);
        image.add(back);
        

        setSize(900,900);
        setLocation(300,0);
        setUndecorated(true);
        setVisible(true);
    }
    
    public void actionPerformed(ActionEvent ae){
        if(ae.getSource() == change){
            try {
            String npin = pin.getText();
            String rpin = Re_pin.getText();

            if(!npin.equals(rpin)){
                JOptionPane.showMessageDialog(null, "Entered pin doesn't match");
                return;
               
            }if(npin.equals("")){
                JOptionPane.showMessageDialog(null,"Please enter New PIN");
                return;

            }if(rpin.equals("")){
                JOptionPane.showMessageDialog(null,"Please re-enter New PIN");
                return;
            }

            Conn conn = new Conn();
            String query1 = "update bank set pin = '"+rpin+"' where pin = '"+pin_number+"'";
            String query2 = "update login set pin = '"+rpin+"' where pin = '"+pin_number+"'";
            String query3 = "update signup3 set pin = '"+rpin+"' where pin = '"+pin_number+"'";

            conn.s.executeUpdate(query1);
            conn.s.executeUpdate(query2);
            conn.s.executeUpdate(query3);
            JOptionPane.showMessageDialog(null, "PIN CHANGED SUCCESSFULLY");
            
            setVisible(false);
            new Transactions(pin_number).setVisible(true);

             } catch (Exception e) {
                System.out.println(e);
            }
        }else{
            setVisible(false);
            new Transactions(pin_number).setVisible(true);

        }
        
    }

    public static void main(String[] args) {
        new Pin_Change("").setVisible(true);
        
    }
}
