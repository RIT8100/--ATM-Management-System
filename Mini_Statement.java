import java.awt.*;
import javax.swing.*;






public class Mini_Statement extends JFrame {

     Mini_Statement() {
    
        setTitle("Mini Statement");
        setLayout(null);

        JLabel text = new JLabel();
        add(text);
        
        JLabel bank = new JLabel("Indian Bank");
        bank.setBounds(150,20,100,20);
        add(bank);







        setSize(400,600);
        setLocation(20,20);
        getContentPane().setBackground(Color.white);
        setVisible(true);




    
    }
    
    

    public static void main(String a[]){
        new Mini_Statement();
    }
}
