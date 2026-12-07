package com.jersey;

import java.util.*;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

@Path("multipleData")
public class GettingMultipleRecordInXML {

    @GET
    @Produces(MediaType.APPLICATION_XML)
    public List<Root> getRoot(){
        Root a1=new Root();
        a1.setName("Ravi");
        a1.setPoints(80);

        Root a2=new Root();
        a2.setName("Arti");
        a2.setPoints(82);

        List<Root> temp=Arrays.asList(a1,a2);
        return temp;
    }
}
