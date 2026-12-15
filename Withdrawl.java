import java.awt.*;
import java.awt.event.*;
import java.sql.ResultSet;
import java.util.Date;
import javax.swing.*;


public class Withdrawl extends JFrame implements ActionListener {

    JButton withdraw , back;
    JTextField amount;
    String pin_number;

    Withdrawl(String pin_number) {

        this.pin_number = pin_number;
        setLayout(null);
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/atm.jpg"));
        Image i2 = i1.getImage().getScaledInstance(900, 900, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image  = new JLabel(i3);
        image.setBounds(0,0,900,900);
        add(image);

        JLabel text = new JLabel("Enter the amount you want to withdraw");
        text.setForeground(Color.white);
        text.setFont(new Font("System", Font.BOLD,16));
        text.setBounds(170,300,400,20);
        image.add(text);

        amount = new JTextField();
        amount.setFont(new Font("Raleway",Font.BOLD,22));
        amount.setBounds(170,350,320,25);
        image.add(amount);

        withdraw = new JButton("Withdraw");
        withdraw.setBounds(355,485,150,30);
        withdraw.addActionListener(this);
        image.add(withdraw);

        back = new JButton("Back");
        back.setBounds(355,520,150,30);
        back.addActionListener(this);
        image.add(back);




        setSize(900,900);
        setLocation(300,0);
        setVisible(true);


    }

    



   public void actionPerformed(ActionEvent ae) {

    if (ae.getSource() == withdraw) {

        String cash_withdraw = amount.getText().trim();

        if (cash_withdraw.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Please enter an amount");
            return;
        }

        try {

            long withdrawalAmount = Long.parseLong(cash_withdraw);

            if (withdrawalAmount <= 0) {
                JOptionPane.showMessageDialog(null, "Amount must be greater than zero");
                return;
            }

            Conn conn = new Conn();

            long balance = 0;

            String query = "SELECT type, amount FROM bank WHERE pin = '" + pin_number + "'";

            ResultSet rs = conn.s.executeQuery(query);

            while (rs.next()) {

                long transactionAmount = Long.parseLong(rs.getString("amount"));

                if (rs.getString("type").equals("Deposit")) {
                    balance += transactionAmount;
                } else if (rs.getString("type").equals("Withdrawl")) {
                    balance -= transactionAmount;
                }
            }

            rs.close();

            if (withdrawalAmount > balance) {

                JOptionPane.showMessageDialog(null, "Insufficient Balance");
                return;

            }

            Date date = new Date();

            String insertQuery = "INSERT INTO bank VALUES('" + pin_number + "','" + date + "','Withdrawl','" + withdrawalAmount + "')";

            conn.s.executeUpdate(insertQuery);

            JOptionPane.showMessageDialog(null, "Rs " + withdrawalAmount + " withdrawn successfully");

            setVisible(false);
            new Transactions(pin_number);

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(null, "Please enter a valid numeric amount");

        } catch (Exception e) {

            System.out.println(e);

        }

    } else if (ae.getSource() == back) {

        setVisible(false);
        new Transactions(pin_number);

    }

}


    public static void main(String a[]){
        new Withdrawl("");
    }



}