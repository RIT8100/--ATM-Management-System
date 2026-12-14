import java.awt.*;
import java.awt.event.*;
import javax.swing.*;





public class Transactions extends JFrame implements ActionListener{
    
    JButton deposit,cash_withdrawl,mini_statement,balance_enquiry,fast_cash,pin_change,exit;

    String pin_number;
    int balance;

    Transactions(String pin_number){
        this.pin_number = pin_number;
        setLayout(null);

        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/atm.jpg"));
        Image i2  = i1.getImage().getScaledInstance(900, 900, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(0,0,900,900);
        add(image);
        
        JLabel text = new JLabel("Please select your Transcation");
        text.setBounds(220,300,700,35);
        text.setForeground(Color.white);
        text.setFont(new Font("System",Font.BOLD,16));
        image.add(text);

        deposit = new JButton("Deposit");
        deposit.setBounds(170,415,150,30);
        deposit.addActionListener(this);
        image.add(deposit);

        cash_withdrawl = new JButton("Cash Withdrwal");
        cash_withdrawl.setBounds(355,415,150,30);
        cash_withdrawl.addActionListener(this);
        image.add(cash_withdrawl);

        fast_cash = new JButton("Fast Cash");
        fast_cash.setBounds(170,450,150,30);
        fast_cash.addActionListener(this);
        image.add(fast_cash);

        mini_statement = new JButton("Mini Statement");
        mini_statement.setBounds(355,450,150,30);
        mini_statement.addActionListener(this);
        image.add(mini_statement);

        pin_change = new JButton("Pin Change");
        pin_change.setBounds(170,485,150,30);
        pin_change.addActionListener(this);
        image.add(pin_change);

        balance_enquiry = new JButton("Balance Enquiry");
        balance_enquiry.setBounds(355,485,150,30);
        balance_enquiry.addActionListener(this);
        image.add(balance_enquiry);

        exit = new JButton("Exit");
        exit.setBounds(355,520,150,30);
        exit.addActionListener(this);
        image.add(exit);

    

        setSize(900, 900);
        setLocation(300,0);
        setUndecorated(true);
        setVisible(true);


    }

    public void actionPerformed(ActionEvent ae){

        if(ae.getSource() == exit){
            System.exit(0);
        
        }else if(ae.getSource() == deposit){
            setVisible(false);
            new Deposit(pin_number).setVisible(true);
        
        }else if(ae.getSource() == cash_withdrawl){
            setVisible(false);
            new Withdrawl(pin_number).setVisible(true);

        }else if(ae.getSource() == fast_cash){
            setVisible(false);
            new Fastcash(pin_number).setVisible(true);
        
        }else if(ae.getSource()== pin_change){
            setVisible(false);
            new Pin_Change(pin_number).setVisible(true);
        }else if(ae.getSource()== balance_enquiry){
            setVisible(false);
            new Balance_Enquiry(pin_number).setVisible(true);
        }else if(ae.getSource() == mini_statement){
            new Mini_Statement(pin_number).setVisible(true);
        }
    }

    


    public static void main(String a[]){

        new Transactions("");
    }

}
