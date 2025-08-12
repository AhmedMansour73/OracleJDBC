package connectDB;

import java.sql.*;

public class ConnectionDB {
    private static final String JDBC_URL = "jdbc:oracle:thin:@//localhost:1521/orclpdb";
    private static final String USER = "hr";
    private static final String PASS = "hr";

    private static Connection con =null;
    private static Statement stat =null;
    private static ResultSet rs =null;
    private static PreparedStatement prepstat=null;

    public static Connection openConnectDB() {
        try {
            return DriverManager.getConnection(JDBC_URL, USER, PASS);
        } catch (SQLException e) {
                System.err.println("Connection failed. Check connection details.");
                e.printStackTrace();
            }
        return null;
    }

    public static void colseconnect()
    {
        try {
            if (rs != null) {
                rs.close();
            }

            if (stat != null) {
                stat.close();
            }

            if (prepstat != null) {
                prepstat.close();
            }

            if (con != null) {
                con.close();
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

    }

}
