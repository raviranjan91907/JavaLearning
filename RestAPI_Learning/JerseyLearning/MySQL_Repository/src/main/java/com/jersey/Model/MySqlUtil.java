package com.jersey.Model;

import java.sql.Connection;
import java.sql.DriverManager;

public class MySqlUtil {
    Connection con=null;

    public Connection getConnection() throws NullPointerException{
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            String url = "jdbc:mysql://localhost:3306/JerseyLearning";
            String root = "root";
            String password = "Rajku@1357";
            con=DriverManager.getConnection(url,root,password);

            return con;

        }
        catch (Exception e){
            System.out.println(e);
        }

        return con;
    }

}
