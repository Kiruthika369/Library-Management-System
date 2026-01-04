import java.sql.*;


public class DBConnection {
public static Connection getConnection() throws Exception {
String url = "jdbc:mysql://localhost:3306/librarydb"; // use SQLite if needed
String user = "root";
String password = "password";
Class.forName("com.mysql.cj.jdbc.Driver");
return DriverManager.getConnection(url, user, password);
}
}