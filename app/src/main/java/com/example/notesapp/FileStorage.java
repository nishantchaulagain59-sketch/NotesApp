package com.example.notesapp;

import android.content.Context;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

public class FileStorage implements DataStorage {
    private static final String FILE_NAME = "notes.json";
    private Context context;
    private Gson gson;

    public FileStorage(Context context) {
        this.context = context;
        gson = new Gson();
    }

    @Override
    public List<Note> getAllNotes() {
        try (FileInputStream fis = context.openFileInput(FILE_NAME);
             InputStreamReader isr = new InputStreamReader(fis);
             BufferedReader br = new BufferedReader(isr)) {
            StringBuilder sb = new StringBuilder();
            String line;
            while ((line = br.readLine()) != null) {
                sb.append(line);
            }
            String json = sb.toString();
            if (json.isEmpty()) {
                return new ArrayList<>();
            }
            Type type = new TypeToken<List<Note>>() {}.getType();
            return gson.fromJson(json, type);
        } catch (IOException e) {
            return new ArrayList<>();
        }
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
        try (FileOutputStream fos = context.openFileOutput(FILE_NAME, Context.MODE_PRIVATE);
             OutputStreamWriter osw = new OutputStreamWriter(fos);
             BufferedWriter bw = new BufferedWriter(osw)) {
            bw.write(json);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}