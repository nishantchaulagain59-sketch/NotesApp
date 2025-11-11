package com.example.notesapp;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class AddNoteActivity extends AppCompatActivity {
    private EditText noteNameEditText;
    private EditText noteContentEditText;
    private Button saveButton;
    private DataStorage storage;
    private boolean useSharedPrefs = true; // Sync with MainActivity (in a real app, use SharedPrefs for this)

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_note);
        noteNameEditText = findViewById(R.id.noteNameEditText);
        noteContentEditText = findViewById(R.id.noteContentEditText);
        saveButton = findViewById(R.id.saveButton);
        storage = useSharedPrefs ? new SharedPrefsStorage(this) : new FileStorage(this);

        saveButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String name = noteNameEditText.getText().toString().trim();
                String content = noteContentEditText.getText().toString().trim();
                if (name.isEmpty() || content.isEmpty()) {
                    Toast.makeText(AddNoteActivity.this, R.string.empty_field_warning, Toast.LENGTH_SHORT).show();
                } else {
                    Note note = new Note(name, content);
                    storage.addNote(note);
                    finish();
                }
            }
        });
    }
}