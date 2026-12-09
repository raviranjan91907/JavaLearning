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

}
