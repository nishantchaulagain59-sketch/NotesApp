package com.example.notesapp;

import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.List;

public class DeleteNoteActivity extends AppCompatActivity {

    private ListView deleteNotesListView;
    private Button deleteButton;
    private DataStorage storage;
    private boolean useSharedPrefs = true;   // consistent with your project
    private List<Note> notes;
    private ArrayAdapter<String> adapter;
    private int selectedPosition = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.deletenote);

        // Initialize views
        deleteNotesListView = findViewById(R.id.deleteNotesListView);
        deleteButton = findViewById(R.id.deleteButton);

        // Choose storage type
        storage = useSharedPrefs ? new SharedPrefsStorage(this) : new FileStorage(this);

        // Load notes into list
        loadNotes();

        // Select a note
        deleteNotesListView.setOnItemClickListener((parent, view, position, id) -> {
            selectedPosition = position;
            deleteNotesListView.setItemChecked(position, true);
        });

        // Delete selected note
        deleteButton.setOnClickListener(v -> {
            if (selectedPosition == -1) {
                Toast.makeText(DeleteNoteActivity.this, "Please select a note to delete", Toast.LENGTH_SHORT).show();
            } else {
                Note noteToDelete = notes.get(selectedPosition);

                // **FIXED — correct delete call**
                storage.deleteNote(noteToDelete.getName());

                Toast.makeText(DeleteNoteActivity.this, "Note deleted", Toast.LENGTH_SHORT).show();

                loadNotes();   // Refresh list after deletion
                selectedPosition = -1;
            }
        });
    }

    private void loadNotes() {
        notes = storage.getAllNotes();
        List<String> noteNames = new ArrayList<>();

        for (Note note : notes) {
            noteNames.add(note.getName());
        }

        adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_single_choice, noteNames);
        deleteNotesListView.setAdapter(adapter);
        deleteNotesListView.setChoiceMode(ListView.CHOICE_MODE_SINGLE);
    }
}
