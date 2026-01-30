package EventRegistrationPackage;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.io.FileInputStream;
import java.util.Properties;

public class DBconnection {

    private static Connection connection = null;

    public static Connection connect() {
        try {
            Properties props = new Properties();

            try (FileInputStream fis = new FileInputStream("config/db.properties")) {
                props.load(fis);
            }

            String jdbcURL = props.getProperty("jdbc.url");
            String username = props.getProperty("jdbc.username");
            String password = props.getProperty("jdbc.password");

            Class.forName("oracle.jdbc.driver.OracleDriver");
            connection = DriverManager.getConnection(jdbcURL, username, password);

            return connection;

        } catch (SQLException | ClassNotFoundException e) {
            System.out.println("Error in establishing connection with database: " + e.getMessage());
        }

        return null;
    }

    public static void closeConnection() {
        try {
            if (connection != null && !connection.isClosed()) {
                connection.close();
            }
        } catch (SQLException e) {
            System.out.println("Error closing connection: " + e.getMessage());
        }
    }
}
