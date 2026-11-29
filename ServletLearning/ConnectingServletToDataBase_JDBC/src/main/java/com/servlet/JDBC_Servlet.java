package com.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

@WebServlet("/register")
public class JDBC_Servlet extends HttpServlet {

    public void service(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException{


        response.setContentType("text/html");
        String userName=request.getParameter("userName");
        String userEmail=request.getParameter("userEmail");
        String userPassword=request.getParameter("userPassword");
        String userCity=request.getParameter("userCity");

        try{
            Class.forName("com.mysql.cj.jdbc.Driver");

            String url="jdbc:mysql://localhost:3306/jdbcLearning";
            String root="root";
            String password="Rajku@1357";

            Connection connection= DriverManager.getConnection(url,root,password);

            String sqlQuery="INSERT INTO servletRegistration (UserName,UserEmail,UserPassword,UserCity) VALUES(?,?,?,?)";
            PreparedStatement pStatement=connection.prepareStatement(sqlQuery);

            pStatement.setString(1,userName);
            pStatement.setString(2,userEmail);
            pStatement.setString(3,userPassword);
            pStatement.setString(4,userCity);

            int result= pStatement.executeUpdate();
            PrintWriter printWriter=response.getWriter();

            if(result!=0){
                printWriter.println("<H1>Your Registration is Done</H1>");
            }
            else{
                printWriter.println("<H1>Your Registration is Not Done</H1>");
            }

            connection.close();
            pStatement.close();
        }
        catch (ClassNotFoundException e){
            e.printStackTrace();
        }
        catch (SQLException e) {
            e.printStackTrace();
        }

    }
}
