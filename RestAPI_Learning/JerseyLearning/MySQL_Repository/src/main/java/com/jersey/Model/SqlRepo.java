package com.jersey.Model;


import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.*;
import java.util.concurrent.ExecutionException;

public class SqlRepo {

    final private MySqlUtil util=new MySqlUtil();
    final private Connection con=util.getConnection();


    private static SqlRepo obj;


    private SqlRepo(){}

    public static SqlRepo getDatabase(){
        if (obj == null) {
            obj = new SqlRepo();
        }

        return obj;
    }

    public List<Student> getStudents(){
        List<Student> st=new ArrayList<>();
        String sqlQuery="Select * from StudentInfo";
        try{
            PreparedStatement pStatement=con.prepareStatement(sqlQuery);
            ResultSet rs=pStatement.executeQuery();
            while(rs.next()){
                Student s=new Student();
                s.setRollNo(rs.getInt(1));
                s.setStudentName(rs.getString(2));
                s.setMarks(rs.getInt(3));
                st.add(s);
            }
        }
        catch(Exception e){
            System.out.println(e);
        }
        return st;
    }

    public Student getStudent(int id){
        String sqlQuery="Select * from StudentInfo Where StudentRollNo=?";
        Student s=new Student();

        try {
            PreparedStatement pStatement=con.prepareStatement(sqlQuery);
            pStatement.setInt(1,id);
            ResultSet rs=pStatement.executeQuery();

            if(rs.next()){
                s.setRollNo(rs.getInt(1));
                s.setStudentName(rs.getString(2));
                s.setMarks(rs.getInt(3));
            }

        }
        catch (Exception e){
            System.out.println(e);
        }

        return s;
    }

    public void addStudent(Student s){
        String name=s.getStudentName();
        int rollNo=s.getRollNo();
        int marks=s.getMarks();

        String sqlQuery="Insert into StudentInfo(StudentRollno,StudentName,StudentMarks) values(?,?,?)";
        try {
            PreparedStatement pStatement = con.prepareStatement(sqlQuery);
            pStatement.setInt(1,rollNo);
            pStatement.setString(2,name);
            pStatement.setInt(3,marks);

            int result=pStatement.executeUpdate();

            String str=result==0 ? "Failed" : "Done";
            System.out.println(str);

        }
        catch (Exception e){
            System.out.println(e);
        }

    }

    public void updateStudent(Student s){
        String sqlQuery="Update StudentInfo Set StudentName=?, StudentMarks=? Where StudentRollNo=?";

        try {
            PreparedStatement pStatement = con.prepareStatement(sqlQuery);
            pStatement.setString(1,s.getStudentName());
            pStatement.setInt(2,s.getMarks());
            pStatement.setInt(3,s.getRollNo());

            pStatement.executeUpdate();
        }
        catch(Exception e){
            System.out.println(e);
        }

    }

    public void deleteStudent(int id){
        String sqlQuery="Delete from StudentInfo where StudentRollno=?";
        try{
            PreparedStatement pStatement=con.prepareStatement(sqlQuery);
            pStatement.setInt(1,id);
            pStatement.executeUpdate();
        }
        catch(Exception e){
            System.out.println(e);
        }
    }



}
