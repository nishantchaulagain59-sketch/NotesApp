package com.example.notesapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private ListView notesListView;
    private Button addNoteButton;
    private Button deleteNoteButton;

    private DataStorage storage;
    private boolean useSharedPrefs = true;

    private ArrayAdapter<String> adapter;
    private List<String> noteNames;

    private static final int ADD_NOTE_REQUEST = 1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Initialize UI
        notesListView = findViewById(R.id.notesListView);
        addNoteButton = findViewById(R.id.addNoteButton);
        deleteNoteButton = findViewById(R.id.deleteNoteButton);

        // Choose storage
        storage = useSharedPrefs ? new SharedPrefsStorage(this) : new FileStorage(this);

        // Load notes initially
        loadNotes();

        // Add note
        addNoteButton.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, AddNoteActivity.class);
            startActivityForResult(intent, ADD_NOTE_REQUEST);
        });

        // Open delete screen
        deleteNoteButton.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, DeleteNoteActivity.class);
            startActivity(intent);
        });
    }

    // FIX: Refresh notes EVERY TIME we return to this screen
    @Override
    protected void onResume() {
        super.onResume();
        loadNotes();
    }

    private void loadNotes() {
        List<Note> notes = storage.getAllNotes();
        noteNames = new ArrayList<>();

        for (Note note : notes) {
            noteNames.add(note.getName());
        }

        adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, noteNames);
        notesListView.setAdapter(adapter);
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == ADD_NOTE_REQUEST) {
            loadNotes(); // Refresh after adding
        }
    }
}
