package com.example.lab03;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import org.w3c.dom.Text;

import java.util.Date;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

public class AddNoteActivity extends AppCompatActivity {

    Button submiteButton;
    EditText title,textContent, userInput;
    TextView display;
    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_add_note);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        submiteButton = findViewById(R.id.button3);
        title = findViewById(R.id.editTextText);
        textContent = findViewById(R.id.editTextText2);
        userInput = findViewById(R.id.editTextText3);
        display = findViewById(R.id.textView7);


        submiteButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String stringOfTitle = title.getText().toString();
                String string0fContent = textContent.getText().toString();
                String stringOfUser = userInput.getText().toString();
                Date currentDate = new Date();

                User user = new User();
                user.setUsername(stringOfUser);

                TextNote note = new TextNote();
                note.setTitle(stringOfTitle);
                note.setTextContent(string0fContent);
                note.createdDate = currentDate;
                note.setOwner(user);
                //show Data
                display.setText(note.display());

                NoteEntity entity = NoteMapper.toEntity(note);

                Context context = view.getContext();
                Executors.newSingleThreadExecutor().execute(() -> {
                    AppDatabase.getInstance(context).noteDao().insert(entity);
                });


            }
        });


    }
}