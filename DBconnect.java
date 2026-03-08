package org.example;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBconnect {
    static Connection DBconnect() throws SQLException {
        String url="jdbc:mysql://localhost:3306/rent";
        String uname="root";
        String password="eswar2310";
        return DriverManager.getConnection(url,uname,password);
    }
}
