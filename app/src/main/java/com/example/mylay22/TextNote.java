package com.example.mylay22;

public class TextNote extends Note{
    //Attribute
    String content;

    //Method
    public void getSummary() {
        System.out.println(getTitle() + ":" + content + "(" + createdDate + ")");
    }
}






