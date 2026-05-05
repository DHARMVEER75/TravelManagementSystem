import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class Conn {
    Connection c;
    Statement s;

    public Conn() throws SQLException {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            c = DriverManager.getConnection("jdbc:mysql://localhost:3306/travel", "root", "pawapuri");
            s = c.createStatement();
        } catch (ClassNotFoundException e) {
            System.out.println(e);
        }
    }
}
