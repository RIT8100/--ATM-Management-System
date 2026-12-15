import java.awt.*;
import java.awt.event.*;
import java.util.Date;
import javax.swing.*;


public class Deposit extends JFrame implements ActionListener {

    JButton deposit , back;
    JTextField amount;
    String pin_number;

    Deposit(String pin_number) {

        this.pin_number = pin_number;
        setLayout(null);
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/atm.jpg"));
        Image i2 = i1.getImage().getScaledInstance(900, 900, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image  = new JLabel(i3);
        image.setBounds(0,0,900,900);
        add(image);

        JLabel text = new JLabel("Enter the amount you want to deposit");
        text.setForeground(Color.white);
        text.setFont(new Font("System", Font.BOLD,16));
        text.setBounds(170,300,400,20);
        image.add(text);

        amount = new JTextField();
        amount.setFont(new Font("Raleway",Font.BOLD,22));
        amount.setBounds(170,350,320,25);
        image.add(amount);

        deposit = new JButton("Deposit");
        deposit.setBounds(355,485,150,30);
        deposit.addActionListener(this);
        image.add(deposit);

        back = new JButton("Back");
        back.setBounds(355,520,150,30);
        back.addActionListener(this);
        image.add(back);




        setSize(900,900);
        setLocation(300,0);
        setVisible(true);


    }

    



  public void actionPerformed(ActionEvent ae){

    if(ae.getSource() == deposit){

        String cash_deposit = amount.getText().trim();

        if(cash_deposit.isEmpty()){

            JOptionPane.showMessageDialog(null, "Please enter an amount");

        } else {

            try {

                long depositAmount = Long.parseLong(cash_deposit);

                if(depositAmount <= 0){

                    JOptionPane.showMessageDialog(null, "Please enter an amount greater than zero");
                    return;

                }

                Conn conn = new Conn();

                Date date = new Date();

                String query = "insert into bank values('"+pin_number+"','"+date+"','Deposit','"+depositAmount+"')";

                conn.s.executeUpdate(query);

                JOptionPane.showMessageDialog(null, "Rs " + depositAmount + " Deposited successfully");

                setVisible(false);
                new Transactions(pin_number);

            } catch(NumberFormatException e){

                JOptionPane.showMessageDialog(null, "Please enter a valid numeric amount");

            } catch(Exception e){

                System.out.println(e);

            }

        }

    } else if(ae.getSource() == back){

        setVisible(false);
        new Transactions(pin_number);

    }

}
    public static void main(String a[]){
        new Deposit("");
    }



}
