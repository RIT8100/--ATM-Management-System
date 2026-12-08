// Source code is decompiled from a .class file using FernFlower decompiler (from Intellij IDEA).
import java.sql.*;

public class Conn {
   Statement s;
   Connection c;

   public Conn() {
      try {
         c = DriverManager.getConnection("jdbc:mysql:///bankmanagementsystem", "root", "rita@1234");
         s = c.createStatement();
      } catch (Exception e) {
         System.out.println(e);
      }

   }
}
