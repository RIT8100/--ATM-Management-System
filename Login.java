import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import javax.swing.*;


public class Login extends JFrame implements ActionListener{
    JButton login , signup , clear;
    JTextField cardTextField;
    JPasswordField pinTextField;
    Login() {

        setTitle("AUTOMATED TELLER MACHINE"); 
        
        setLayout(null);
        
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/logo.jpg"));
        Image i2 = i1.getImage().getScaledInstance(100, 100, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel label = new JLabel(i3);
        label.setBounds(70,10,100,100);
        add(label);        

        JLabel text = new JLabel("Welcome to ATM"); 
        text.setFont(new Font("Osward", Font.BOLD,38));
        text.setBounds(200,40,400,40);
        add(text);
        
        JLabel Card_No = new JLabel("Card No: "); 
        Card_No.setFont(new Font("Raleway", Font.BOLD,28));
        Card_No.setBounds(120,150,150,30);
        add(Card_No);

        cardTextField = new JTextField(); 
        cardTextField.setBounds(300,150,230,30);
        cardTextField.setFont(new Font("Arial", Font.BOLD,14));
        add(cardTextField);
        
        JLabel pin = new JLabel("PIN: "); 
        pin.setFont(new Font("Raleway", Font.BOLD,28));
        pin.setBounds(120,220,250,40);
        add(pin);

        pinTextField = new JPasswordField(); 
        pinTextField.setBounds(300,220,230,30);
        pinTextField.setFont(new Font("Arial", Font.BOLD,14));
        add(pinTextField);


        login = new JButton("SIGN IN");
        login.setBounds(300,300,100,30);
        login.setBackground(Color.black);
        login.setForeground(Color.white);
        login.addActionListener(this);
        add(login);
        
        clear = new JButton("CLEAR");
        clear.setBounds(430,300,100,30);
        clear.setBackground(Color.black);
        clear.setForeground(Color.white);
        clear.addActionListener(this);
        add(clear);
        
        signup = new JButton("SIGN UP");
        signup.setBounds(300,350,230,30);
        signup.setBackground(Color.black);
        signup.setForeground(Color.white);
        signup.addActionListener(this); 
        add(signup);

        getContentPane().setBackground(Color.white);
        
        setSize(800,480);
        setVisible(true);
        setLocation(350,200);
    }

    public void actionPerformed(ActionEvent ae){
        
        if(ae.getSource() == clear){

            cardTextField.setText("");
            pinTextField.setText("");
        }
        else if(ae.getSource() == login){
            System.out.println("LOGIN BUTTON TAPPED");
            Conn conn = new Conn();
            String card_number = cardTextField.getText();
            String pin_number = pinTextField.getText();
            String query = "select * from login where card_number = '"+card_number+"'and pin = '"+pin_number+"'";
            
            try {
                ResultSet rs = conn.s.executeQuery(query);
                if(rs.next()){
                    setVisible(false);
                    new Transactions(pin_number).setVisible(true);
                }else{
                    JOptionPane.showMessageDialog(null, "Incorrect Card Number or Pin");
                }

            } catch (Exception e) {
                System.out.println(e);

            }


        }
        else if(ae.getSource() == signup){
            setVisible(false);
            new Signup1().setVisible(true);
        }
    }
    public static void main(String a[]){
        new Login();
    }
}
 