package com.jersey.Controller;

import com.jersey.Model.SqlRepo;
import com.jersey.Model.Student;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import java.util.List;


@Path("controller")
public class StudentController {

    SqlRepo database= SqlRepo.getDatabase();

    @GET
    @Path("data")
    @Produces({MediaType.APPLICATION_XML,MediaType.APPLICATION_JSON})
    public List<Student> getStudents(){
        return database.getStudents();
    }

    @POST
    @Path("addStudent")
    @Produces({MediaType.APPLICATION_XML,MediaType.APPLICATION_JSON})
    @Consumes({MediaType.APPLICATION_XML,MediaType.APPLICATION_JSON})
    public Student addStudent(Student s){
        database.addStudent(s);
        return s;
    }

    @GET
    @Path("data/{id}")
    @Produces({MediaType.APPLICATION_XML,MediaType.APPLICATION_JSON})
    public Student getStudent(@PathParam("id") int id){
        return database.getStudent(id);
    }

    @PUT
    @Path("update")
    @Produces({MediaType.APPLICATION_XML,MediaType.APPLICATION_JSON})
    @Consumes({MediaType.APPLICATION_XML,MediaType.APPLICATION_JSON})
    public Student updateStudent(Student s){
        if(database.getStudent(s.getRollNo()).getRollNo()==0){
            database.addStudent(s);
        }
        else{
            database.updateStudent(s);
        }

        return s;
    }

    @DELETE
    @Path("Delete/{id}")
    @Produces({MediaType.APPLICATION_XML,MediaType.APPLICATION_JSON})
    @Consumes({MediaType.APPLICATION_XML,MediaType.APPLICATION_JSON})
    public Student DeleteStudent(@PathParam("id") int id){
        Student s=database.getStudent(id);
        if(s.getRollNo()!=0){
            database.deleteStudent(id);
        }

        return s;
    }

}
