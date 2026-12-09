package com.jersey;

import jakarta.annotation.PostConstruct;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;

import java.util.*;

@Path("resource")
public class AlienResource {

    AlienRepository repo=new AlienRepository();

    @GET
    @Produces(MediaType.APPLICATION_XML)
    public List<Alien> getData(){
        System.out.println("This is alien");
        return repo.getAliens();

    }

    @GET
    @Path("alienXML/{id}")
    @Produces(MediaType.APPLICATION_XML)
    public Alien getAlienXML(@PathParam("id") int id){
        return repo.getAlien(id);
    }

    @GET
    @Path("alienJSON/{id}")
    @Produces(MediaType.APPLICATION_JSON)
    public Alien getAlienJSON(@PathParam("id") int id){
        return repo.getAlien(id);
    }

    @GET
    @Path("alienJSONandXML/{id}")
    @Produces({MediaType.APPLICATION_JSON,MediaType.APPLICATION_XML})
    public Alien getAlienJSONandXML(@PathParam("id") int id){
        return repo.getAlien(id);
    }


    @POST
    @Path("alien")
    public Alien createAlien(Alien a1){

        System.out.println(a1);

        repo.createAlien(a1);
        return a1;
    }
}
