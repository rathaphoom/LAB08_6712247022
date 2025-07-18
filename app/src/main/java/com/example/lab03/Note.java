package com.example.lab03;

import java.util.Date;

public abstract class Note {
    //Attribute
     protected String title;
     protected Date createdDate;
     protected User owner;

    //getter method
     public String getTitle(){
        return title;
    }
     public Date getCreatedDate(){
        return createdDate;
    }
     public User getOwner() {return owner;}

    //setter method
    public void setTitle(String title){
        this.title = title;
    }
    public void setCreatedDate(Date createdDate){
        this.createdDate = createdDate;
    }
    public void setOwner(User owner) {this.owner = owner;}

    //Change signature
    //Method
     public abstract String display();

}