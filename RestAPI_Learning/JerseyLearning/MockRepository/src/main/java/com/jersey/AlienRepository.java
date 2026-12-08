package com.jersey;


import java.util.*;
public class AlienRepository {

    List<Alien> aliens;

    public AlienRepository(){
        aliens=new ArrayList<>();

        Alien a1=new Alien();
        a1.setId(1);
        a1.setName("Neha");
        a1.setPoints(89);

        Alien a2=new Alien();
        a2.setId(2);
        a2.setName("Arti");
        a2.setPoints(90);

        aliens.add(a1);
        aliens.add(a2);

    }

    public List<Alien> getAliens(){
        return aliens;
    }

    public Alien getAlien(int id){

        for(Alien el: aliens){
           if(el.getId()==id) return el;
        }

        return null;

    }

    public void createAlien(Alien a1){
        aliens.add(a1);
    }

}
