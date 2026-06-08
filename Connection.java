package megickdbt.shop;

import java.sql.DriverManager;
import java.sql.SQLException;

public class Connection {

    private static final String URL = "jdbc:postgresql://localhost:5432/megickdb?currentSchema=magic_shop";
    private static final String USER = "postgres";
    private static final String PASS = "4443";

    public static java.sql.Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASS);
    }
}