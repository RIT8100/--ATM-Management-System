import java.awt.*;
import java.awt.event.*;
import java.util.Date;
import javax.swing.*;

public class Withdrawl extends JFrame implements ActionListener {

    JButton withdraw, back;
    JTextField amount;
    String pin_number;
    int balance;

    Withdrawl(String pin_number, int balance) {

        this.balance = balance;
        this.pin_number = pin_number;

        setLayout(null);

        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/atm.jpg"));
        Image i2 = i1.getImage().getScaledInstance(900, 900, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);

        JLabel image = new JLabel(i3);
        image.setBounds(0, 0, 900, 900);
        add(image);

        JLabel text = new JLabel("Enter the amount you want to withdraw");
        text.setForeground(Color.white);
        text.setFont(new Font("System", Font.BOLD, 16));
        text.setBounds(170, 300, 400, 20);
        image.add(text);

        amount = new JTextField();
        amount.setFont(new Font("Raleway", Font.BOLD, 22));
        amount.setBounds(170, 350, 320, 25);
        image.add(amount);

        withdraw = new JButton("Withdraw");
        withdraw.setBounds(355, 485, 150, 30);
        withdraw.addActionListener(this);
        image.add(withdraw);

        back = new JButton("Back");
        back.setBounds(355, 520, 150, 30);
        back.addActionListener(this);
        image.add(back);

        setSize(900, 900);
        setLocation(300, 0);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae) {

        if (ae.getSource() == withdraw) {

            String cash_withdraw = amount.getText().trim();
            Date date = new Date();

            if (cash_withdraw.equals("")) {

                JOptionPane.showMessageDialog(null, "Please enter a valid amount");

            } else {

                try {

                    int withdrawal_amount = Integer.parseInt(cash_withdraw);

                    if (withdrawal_amount > balance) {

                        JOptionPane.showMessageDialog(null, "You don't have sufficient balance");

                    } else if (withdrawal_amount <= 0) {

                        JOptionPane.showMessageDialog(null, "Please enter a valid amount");

                    } else {

                        Conn conn = new Conn();

                        String query = "insert into bank values('" + pin_number + "','" + date + "','Withdrawal','" + withdrawal_amount + "')";

                        conn.s.executeUpdate(query);

                        JOptionPane.showMessageDialog(null, "Rs " + withdrawal_amount + " withdrawn successfully");

                        setVisible(false);
                        new Transactions(pin_number).setVisible(true);
                    }

                } catch (NumberFormatException e) {

                    JOptionPane.showMessageDialog(null, "Please enter numbers only");

                } catch (Exception e) {

                    System.out.println(e);
                }
            }

        } else if (ae.getSource() == back) {

            setVisible(false);
            new Transactions(pin_number).setVisible(true);
        }
    }

    public static void main(String a[]) {

        // Dummy PIN and balance for testing
        new Withdrawl("1234", 10000);
    }
}