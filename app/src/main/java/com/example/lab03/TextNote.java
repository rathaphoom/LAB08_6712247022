package com.example.lab03;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class TextNote extends Note {
    //Attribute
    private String textContent;


    //getter method
    public String getTextContent(){
        return textContent;
    }

    //setter method
    public void setTextContent(String inputText){
        this.textContent = inputText;
    }

    //method
    @Override
    public String display() {
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy HH : mm", Locale.getDefault());
        String ownerName = (getOwner() != null) ? getOwner().getUsername() : "Unknown User";
        return getTitle() + ": " + textContent + " (" + sdf.format(getCreatedDate()) + ")"+ "/nOwner: " + ownerName;
    }
}
