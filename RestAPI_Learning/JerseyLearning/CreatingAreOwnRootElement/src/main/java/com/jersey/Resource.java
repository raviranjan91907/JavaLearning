package com.jersey;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;



@Path("resource")
public class Resource {

    @GET
    @Produces(MediaType.APPLICATION_XML)
    public Root getRoot(){
        Root a1=new Root();
        a1.setName("Ravi");
        a1.setPoints(80);

        return a1;
    }
}
