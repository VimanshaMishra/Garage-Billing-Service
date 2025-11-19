package config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBconfig {
    private static final String url="jdbc:mysql://localhost:3306/garage";
    private static final String user="root";
    private static final String password="Rigel@2128";
    public static Connection getConnection() throws SQLException{
       return DriverManager.getConnection(url,user,password);
    }
}
