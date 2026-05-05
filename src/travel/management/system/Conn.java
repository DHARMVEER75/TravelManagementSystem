package travel.management.system;

import java.sql.*;

public class Conn {
    public Connection c;
    public Statement s;

    public Conn() {
        try {
            // Load MySQL JDBC Driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Connect to your database
            c = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/travelmanagementsystem", // DB URL
                "root",                                                // DB username
                "pawapuri"                                        // DB password
            );

            s = c.createStatement();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
