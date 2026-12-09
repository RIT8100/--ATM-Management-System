import java.awt.*;
import javax.swing.*;


public class Signup3 extends JFrame{
    
    JRadioButton r1 , r2 , r3 , r4;
    JCheckBox c1, c2, c3, c4, c5, c6, c7;
    JButton submit , cancel;

    Signup3(){

        setLayout(null);

        JLabel l1 = new JLabel("Page 3: Account Details");
        l1.setFont(new Font("Raleway", Font.BOLD, 22));
        l1.setBounds(280,40,400,40);
        add(l1);
    


        JLabel type = new JLabel("Account Type");
        type.setFont(new Font("Raleway", Font.BOLD, 22));
        type.setBounds(100,140,200,30);
        add(type);

        r1 = new JRadioButton("Savings Account");
        r1.setFont(new Font("Raleway", Font.BOLD,16));
        r1.setBackground(Color.white);
        r1.setBounds(100,180,250,20);
        add(r1);

        r2 = new JRadioButton("Fixed Deposit Account");
        r2.setBackground(Color.white);
        r2.setFont(new Font("Raleway", Font.BOLD,16));
        r2.setBounds(350,180,250,20);
        add(r2);

        r3 = new JRadioButton("Current Account");
        r3.setBackground(Color.white);
        r3.setFont(new Font("Raleway", Font.BOLD,16));
        r3.setBounds(100,220,250,20);
        add(r3);
        
        r4 = new JRadioButton("Recurring Deposit Account");
        r4.setBackground(Color.white);
        r4.setFont(new Font("Raleway", Font.BOLD,16));
        r4.setBounds(350,220,250,20);
        add(r4);

        ButtonGroup group_account = new ButtonGroup();
        group_account.add(r1);
        group_account.add(r2);
        group_account.add(r3);
        group_account.add(r4);

        JLabel card_no = new JLabel("Card Number");
        card_no.setFont(new Font("Raleway", Font.BOLD, 22));
        card_no.setBounds(100,300,200,30);
        add(card_no);

        JLabel number = new JLabel("XXXX-XXXX-XXXX-3124");
        number.setFont(new Font("Raleway", Font.BOLD, 22));
        number.setBounds(330,300,400,30);
        add(number);
        
        JLabel card_details = new JLabel("YOUR 16 DIGIT CARD NUMBER");
        card_details.setFont(new Font("Raleway", Font.BOLD, 12));
        card_details.setBounds(100,330,400,20);
        add(card_details);

        JLabel pin = new JLabel("PIN");
        pin.setFont(new Font("Raleway", Font.BOLD, 22));
        pin.setBounds(100,370,200,30);
        add(pin);

        JLabel pin_number = new JLabel("XXXX");
        pin_number.setFont(new Font("Raleway", Font.BOLD, 22));
        pin_number.setBounds(330,370,400,30);
        add(pin_number);

        JLabel pin_details = new JLabel("YOUR PIN NUMBER");
        pin_details.setFont(new Font("Raleway", Font.BOLD, 12));
        pin_details.setBounds(100,400,300,15);
        add(pin_details);


        JLabel services = new JLabel("Services Required");
        services.setFont(new Font("Raleway", Font.BOLD, 22));
        services.setBounds(100,450,400,30);
        add(services);

        c1 = new JCheckBox("ATM CARD");
        c1.setBackground(Color.white);
        c1.setFont(new Font("Raleway",Font.BOLD, 16));
        c1.setBounds(100,500,200,30);
        add(c1);
        
        c2 = new JCheckBox("INTERNET BANKING");
        c2.setBackground(Color.white);
        c2.setFont(new Font("Raleway",Font.BOLD, 16));
        c2.setBounds(350,500,200,30);
        add(c2);

        c3 = new JCheckBox("MOBILE BANKING");
        c3.setBackground(Color.white);
        c3.setFont(new Font("Raleway",Font.BOLD, 16));
        c3.setBounds(100,550,200,30);
        add(c3);

        c4 = new JCheckBox("EMAIL ALERTS");
        c4.setBackground(Color.white);
        c4.setFont(new Font("Raleway",Font.BOLD, 16));
        c4.setBounds(350,550,200,30);
        add(c4);

        c5 = new JCheckBox("CHEQUE BOOK");
        c5.setBackground(Color.white);
        c5.setFont(new Font("Raleway",Font.BOLD, 16));
        c5.setBounds(100,600,200,30);
        add(c5);

        c6 = new JCheckBox("E-STATEMENT");
        c6.setBackground(Color.white);
        c6.setFont(new Font("Raleway",Font.BOLD, 16));
        c6.setBounds(350,600,200,30);
        add(c6);

        c7 = new JCheckBox("I Hereby declares that the information mentioned above are correct to the best of my knowledge");
        c7.setBackground(Color.white);
        c7.setFont(new Font("Raleway",Font.BOLD, 12));
        c7.setBounds(100,680,600,30);
        add(c7);

        submit = new JButton("SUBMIT");
        submit.setBackground(Color.BLACK);
        submit.setForeground(Color.WHITE);
        submit.setFont(new Font("Raleway", Font.BOLD,14));
        submit.setBounds(250,720,100,30);
        add(submit);

        cancel = new JButton("CANCEL");
        cancel.setBackground(Color.BLACK);
        cancel.setForeground(Color.WHITE);
        cancel.setFont(new Font("Raleway", Font.BOLD,14));
        cancel.setBounds(420,720,100,30);
        add(cancel);

        getContentPane().setBackground(Color.WHITE);
        
        setSize(850,820);
        setLocation(350,0);
        setVisible(true);

    }





    public static void main(String[] args) {
        new Signup3();
    }



}
