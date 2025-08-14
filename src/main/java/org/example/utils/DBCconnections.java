package org.example.utils;


import java.sql.*;

public class DBCconnections {

    public static Connection connection = null ;
    static {
        try {
//            connection = DriverManager.getConnection("jdbc:postgresql://dpg-d2bkathr0fns73fpla20-a.oregon-postgres.render.com/first_sms","doniyor","YM3CUGi8B2aK1PSzYbpLConea4OSIdn9");
           connection = DriverManager.getConnection("jdbc:postgresql://localhost:5432/postgres","postgres","root123");
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }


    public static Statement getStatement() {
        try {
            return connection.createStatement();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }


}
