package com.example.notesapp;

import java.util.List;

public interface DataStorage {
    List<Note> getAllNotes();
    void addNote(Note note);
    void deleteNote(String name);
}