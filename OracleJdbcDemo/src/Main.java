import connectDB.ConnectionDB;
import connectDB.Services;

import java.sql.*;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        try {
            Services.createTable();
            Services.insertWithStatement();

            Connection conn= ConnectionDB.openConnectDB();

            Services.insertWithPreparedStatement(conn);
            Services.callStoredProcedure(conn , 1);

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

    }
}