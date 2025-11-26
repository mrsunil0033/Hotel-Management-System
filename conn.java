import java.sql.*;

public class conn {
    Connection con;
    Statement stm;
    ResultSet rs;

    public conn() {
        try {
            // Load MySQL JDBC Driver
            Class.forName("com.mysql.cj.jdbc.Driver");
            con = DriverManager.getConnection("jdbc:mysql://localhost:3307/login", "root", "");
            System.out.println("Database Connected Successfully");
            stm = con.createStatement();
        } catch (Exception e) {
            System.out.println("Not connected to the database!");
            e.printStackTrace();  // Print error details for debugging
        }
    }

    public Connection getConnection() {
        return con;
    }

    public Statement getStatement() {
        return stm;
    }

  
    }

