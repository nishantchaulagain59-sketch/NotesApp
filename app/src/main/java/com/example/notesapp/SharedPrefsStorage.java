package com.example.notesapp;

import android.content.Context;
import android.content.SharedPreferences;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

public class SharedPrefsStorage implements DataStorage {
    private static final String PREFS_NAME = "notes_prefs";
    private static final String NOTES_KEY = "notes_list";
    private SharedPreferences prefs;
    private Gson gson;

    public SharedPrefsStorage(Context context) {
        prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
        gson = new Gson();
    }

    @Override
    public List<Note> getAllNotes() {
        String json = prefs.getString(NOTES_KEY, null);
        if (json == null) {
            return new ArrayList<>();
        }
        Type type = new TypeToken<List<Note>>() {}.getType();
        return gson.fromJson(json, type);
    }

    @Override
    public void addNote(Note note) {
        List<Note> notes = getAllNotes();
        notes.add(note);
        saveNotes(notes);
    }

    @Override
    public void deleteNote(String name) {
        List<Note> notes = getAllNotes();
        notes.removeIf(note -> note.getName().equals(name));
        saveNotes(notes);
    }

    private void saveNotes(List<Note> notes) {
        String json = gson.toJson(notes);
        prefs.edit().putString(NOTES_KEY, json).apply();
    }
}
