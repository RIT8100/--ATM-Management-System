import java.sql.*;

public class BankOperations{

    public long getBalance(String pin_number) {

        long balance = 0;

        try {

            Conn conn = new Conn();

            String query = "SELECT type, amount FROM bank WHERE pin = '" + pin_number + "'";

            ResultSet rs = conn.s.executeQuery(query);

            while(rs.next()) {

                String type = rs.getString("type");
                long amount = Long.parseLong(rs.getString("amount"));

                if(type.equals("Deposit")) {

                    balance += amount;

                } else if(type.equals("Withdrawl")) {
                    
                    balance -= amount;
                    
                }

            }

            rs.close();

        } catch(Exception e) {

            System.out.println(e);

        }

        return balance;
    }

    public static void main(String[] args) {

        BankOperations operations = new BankOperations();

        long balance = operations.getBalance("2003");

        System.out.println("Current Balance: " + balance);

}
}