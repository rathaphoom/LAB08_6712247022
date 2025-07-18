package com.example.lab03;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.SearchView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import org.w3c.dom.Text;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.concurrent.Executors;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class DisplayNoteActivity extends AppCompatActivity {

    Button searchButton;
    ProgressBar progressBar;
    SearchView searchView;
    TextView display, showNote, showNoteFromAPI;

    @SuppressLint({"WrongViewCast", "MissingInflatedId"})
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_display_note);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        searchButton = findViewById(R.id.button6);
        progressBar = findViewById(R.id.progressBar2);
        searchView = findViewById(R.id.searchView);
        display = findViewById(R.id.textView3);
        showNote = findViewById(R.id.textView4);
        showNoteFromAPI = findViewById(R.id.textView5);

        //ดึงฐานข้อมูลจาก API มา show
        //Context context = view.getContext();
        //load data from db
//        Executors.newSingleThreadExecutor().execute(() -> {
//            List<NoteEntity> entities = AppDatabase.getInstance(this).noteDao().getAll();
//            List<Note> notes = new ArrayList<>();
//            for (NoteEntity e : entities) {
//                notes.add(NoteMapper.fromEntity(e));
//            }
//
//            //display on UI thread
//            runOnUiThread(() -> {
//                StringBuilder sb = new StringBuilder();
//                for (Note n : notes) {
//                    sb.append(n.display()).append("\n");
//                }
//                showNote.setText(sb.toString());
//            });
//        });

        //load from API
        Retrofit retrofit = new Retrofit.Builder()
                .baseUrl("https://jsonplaceholder.typicode.com/")
                .addConverterFactory(GsonConverterFactory.create())
                .build();

        APIService apiService = retrofit.create(APIService.class);
        Call<List<TextNote>> call = apiService.getTextNote();

        call.enqueue(new Callback<List<TextNote>>() {
            @Override
            public void onResponse(Call<List<TextNote>> call, Response<List<TextNote>> response) {
                if (!response.isSuccessful()) {
                    showNoteFromAPI.setText("Error Code: " + response.code());
                    return;
                }

                List<TextNote> notes = response.body();
                StringBuilder builder = new StringBuilder();
                for(TextNote n :notes) {
                    builder.append("Title: ").append(n.getTitle()).append("\n")
                            .append("Body: ").append(n.getTextContent()).append("\n\n");
                }
                showNoteFromAPI.setText(builder.toString());
            }

            @Override
            public void onFailure(Call<List<TextNote>> call, Throwable t){
                showNoteFromAPI.setText("Failed: " + t.getMessage());
            }
        });

        searchButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                //1.show progress bar
                progressBar.setVisibility(View.VISIBLE);
                display.setText("");
                //2.create thread
                new Thread(() -> {
                    String query = searchView.getQuery().toString();
                    List<TextNote> foundNotes = new ArrayList<>();
                    //2.1 delay/sleep 2 seconds
                    try {
                        Thread.sleep(2000);
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                    //2.2 load data from database
                    //2.3 back to main thread
                    runOnUiThread(() -> {
                        //2.4 remove progress bar
                        progressBar.setVisibility(View.GONE);
                        //2.5 go to AddNoteActivity
                        if (foundNotes.isEmpty()) {
                            display.setText("ไม่พบข้อมูล"); // <<<<<<<<<<< นี่คือส่วนที่เพิ่ม
                        } else {
                            // แสดงข้อมูลที่พบตามปกติ
                            StringBuilder sb = new StringBuilder();
                            for (TextNote note : foundNotes) {
                                // sb.append(note.toString()).append("\n"); // หรือวิธีที่คุณแสดงผล Note
                            }
                            display.setText(sb.toString());
                        }
                    });
                }).start();

            }
        });
    }
}






