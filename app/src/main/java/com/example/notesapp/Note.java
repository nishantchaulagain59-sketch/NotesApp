package com.example.notesapp;

import com.google.gson.annotations.SerializedName;

public class Note {
    @SerializedName("name")
    private String name;

    @SerializedName("content")
    private String content;

    public Note(String name, String content) {
        this.name = name;
        this.content = content;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }
}