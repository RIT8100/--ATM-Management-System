import java.awt.*;
import java.sql.*;
import javax.swing.*;







public class Mini_Statement extends JFrame {
    String pin_number;

     Mini_Statement(String pin_number) {
        this.pin_number = pin_number;

        setTitle("Mini Statement");
        setLayout(null);

        JLabel mini = new JLabel();
        add(mini);
        
        JLabel bank = new JLabel("Indian Bank");
        bank.setBounds(150,20,100,20);
        add(bank);

        JLabel card = new JLabel();
        card.setBounds(20,80,300,20);
        add(card);

        JLabel balance = new JLabel();
        balance.setBounds(20,400,300,20);
        add(balance);


        try {

            Conn conn = new Conn();
            ResultSet rs = conn.s.executeQuery("select * from login where pin = '"+pin_number+"'");
            while(rs.next()){
                card.setText("card_number: "+rs.getString("card_number").substring(0,4) + "XXXXXXXX" +rs.getString("card_number").substring(12));
            }


        } catch (Exception e) {
            System.out.println(e);
        }
        try {
            Conn conn = new Conn();
            long bal = 0;

            StringBuilder statement = new StringBuilder("<html>");

            ResultSet rs = conn.s.executeQuery(
                "select * from bank where pin = '" + pin_number + "'"
            );

            while (rs.next()) {

                statement.append(rs.getString("date"))
                        .append("&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;")
                        .append(rs.getString("type"))
                        .append("&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;")
                        .append(rs.getString("amount"))
                        .append("<br><br>");

                long transactionAmount = Long.parseLong(rs.getString("amount"));

                if (rs.getString("type").equals("Deposit")) {
                    bal += transactionAmount;

                } else if (rs.getString("type").equals("Withdrawl")) {
                    bal -= transactionAmount;

                }
            }

            statement.append("</html>");

            mini.setText(statement.toString());

            balance.setText("Your Account Balance is Rs: " + bal);

        } catch (Exception e) {
            System.out.println(e);
        }
        mini.setBounds(20,140,350,250);

        setSize(400,600);
        setLocation(20,20);
        getContentPane().setBackground(Color.white);
        setVisible(true);




    
    }
    
    

    public static void main(String a[]){
        new Mini_Statement("");
    }
}
