import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import java.util.Date;
import javax.swing.*;


public class Fastcash extends JFrame implements ActionListener{
    
    JButton deposit, cash_withdrawl, mini_statement, balance_enquiry, fast_cash, pin_change, exit;

    String pin_number;

    Fastcash(String pin_number){
        this.pin_number = pin_number;
        setLayout(null);

        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/atm.jpg"));
        Image i2  = i1.getImage().getScaledInstance(900, 900, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(0,0,900,900);
        add(image);
        
        JLabel text = new JLabel("SELECT WITHDRAWL AMOUNT");
        text.setBounds(220,300,700,35);
        text.setForeground(Color.white);
        text.setFont(new Font("System",Font.BOLD,16));
        image.add(text);

        deposit = new JButton("Rs 100");
        deposit.setBounds(170,415,150,30);
        deposit.addActionListener(this);
        image.add(deposit);

        cash_withdrawl = new JButton("Rs 500");
        cash_withdrawl.setBounds(355,415,150,30);
        cash_withdrawl.addActionListener(this);
        image.add(cash_withdrawl);

        fast_cash = new JButton("Rs 1000");
        fast_cash.setBounds(170,450,150,30);
        fast_cash.addActionListener(this);
        image.add(fast_cash);

        mini_statement = new JButton("Rs 2000");
        mini_statement.setBounds(355,450,150,30);
        mini_statement.addActionListener(this);
        image.add(mini_statement);

        pin_change = new JButton("Rs 5000");
        pin_change.setBounds(170,485,150,30);
        pin_change.addActionListener(this);
        image.add(pin_change);

        balance_enquiry = new JButton("Rs 10000");
        balance_enquiry.setBounds(355,485,150,30);
        balance_enquiry.addActionListener(this);
        image.add(balance_enquiry);

        exit = new JButton("Back");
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
            setVisible(false);
            new Transactions(pin_number).setVisible(true);
            return;
        }

        String amount = ((JButton)ae.getSource()).getText().substring(3);

        Conn c = new Conn();

        try {

            ResultSet rs = c.s.executeQuery(
                "SELECT * FROM bank WHERE pin = '"+pin_number+"'"
            );

            long balance = 0;

            while(rs.next()){

                long transactionAmount = Long.parseLong(
                    rs.getString("amount")
                );

                if(rs.getString("type").equals("Deposit")){

                    balance += transactionAmount;

                }else if(rs.getString("type").equals("Withdrawl")){

                    balance -= transactionAmount;
                }
            }
            

            System.out.println("PIN: " + pin_number);
            System.out.println("Calculated Balance: " + balance);
            System.out.println("Withdrawal Amount: " + amount);

            if(balance < Long.parseLong(amount)){

                JOptionPane.showMessageDialog(null, "Insufficient Balance");
                rs.close();
                c.c.close();
                return;
            }

            rs.close();

            Date date = new Date();

            String query = "insert into bank values('"+pin_number+"','"+date+"','Withdrawl','"+amount+"')";

            c.s.executeUpdate(query);

            c.c.close();

            JOptionPane.showMessageDialog(null, "Rs " + amount + " Debited successfully");

            setVisible(false);
            new Transactions(pin_number).setVisible(true);

        } catch (Exception e) {
            e.printStackTrace();
        }
}    public static void main(String a[]){

        new Fastcash("");
    }

}
