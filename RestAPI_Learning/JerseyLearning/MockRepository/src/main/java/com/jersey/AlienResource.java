package com.jersey;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

import java.util.*;

@Path("resource")
public class AlienResource {

    @GET
    @Produces(MediaType.APPLICATION_XML)
    public List<Alien> getData(){
        AlienRepository alien=new AlienRepository();

        return alien.getAliens();

    }
}
