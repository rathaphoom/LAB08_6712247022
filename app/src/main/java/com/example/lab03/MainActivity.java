package com.example.lab03;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.media.tv.TvContract;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ProgressBar;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {
    Button aboutmeButton;
    Button addNote;
    Button DisplayNote;
    ImageView logo;
    ProgressBar progressBar;

    @SuppressLint("WrongViewCast")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        aboutmeButton = findViewById(R.id.button);
        logo = findViewById(R.id.imageView);
        logo.setImageResource(R.drawable.moncan);

        aboutmeButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                System.out.println("click");
                Intent aboutMeAct = new Intent(getApplicationContext(), AboutMeActivity.class);
                startActivity(aboutMeAct);
            }
        });

        addNote = findViewById(R.id.button4);
        addNote.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                System.out.println("click");
                Intent addNoteAct = new Intent(getApplicationContext(), AddNoteActivity.class);
                startActivity(addNoteAct);
            }
        });
        progressBar = findViewById(R.id.progressBar);
        progressBar.setVisibility(View.GONE);
        DisplayNote = findViewById(R.id.button5);
        DisplayNote.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                progressBar.setVisibility(View.VISIBLE);
                new  Thread(() -> {
                    //
                    try {
                        Thread.sleep(2000);
                    } catch (InterruptedException e){
                        e.printStackTrace();
                    }
                    //
                    runOnUiThread(() -> {
                        //
                        progressBar.setVisibility(View.GONE);
                    });

                    Intent displayNoteAct = new Intent(getApplicationContext(),DisplayNoteActivity.class);
                    startActivity(displayNoteAct);
                }).start();

            }
        });
    }
}

//    public static void main(String[] args) {
//        Note note1 = new Note();
//        Note noteToKim = new Note();
//
//        note1.title = "MyDay";
//        note1.context = "I Have a good day , I very happy.";
//        note1.createdDate = "18/07/2025";
//        note1.getSummary();
//        noteToKim.title = "How are you Kim";
//        noteToKim.context = "How are you Kim? , You Okay?";
//        noteToKim.createdDate = "19/07/2025";
//        noteToKim.getSummary();

//        TextNote textNote1 = new TextNote();
//        textNote1.setTitle("OOP homework");
//        textNote1.textContent = "Do Lab4 and sent in the Google classroom.";
//        textNote1.setTextContent("Do Lab4 and sent in the Google classroom.");
//        textNote1.setCreatedDate("16 June 2025");
//        textNote1.display();
//
//        User userA = new User();
//        User userB = new User();
//
//        userA.setUsername("Abunabi");
//        userA.setEmail("Abunabilnwza002@gmail.com");
//        userA.setAge(31);
//        userA.setRole("Lawyer");
//        userA.setDateLogin("11/02/1999");
//        userA.login();
//        userA.write();
//        userA.updateProfile();
//        userA.logout();
//
//        userB.setUsername("Kamiaotumpud");
//        userB.setEmail("Kamiaotumpad_HanSomeAndTheCool@gmail.com");
//        userB.setAge(89);
//        userB.setRole("singer");
//        userB.setDateLogin("29/02/2028");
//        userB.resetPassword();
//        userB.login();
//        userB.write();
//        userB.updateProfile();
//        userB.logout();
//
//        Checklistnote checklist = new Checklistnote();
//        checklist.setTitle("My Days");
//        checklist.setCreatedDate("07/08/2025");
//        List<String> items = new ArrayList<>();
//        items.add("Work homework");
//        items.add("Listen music");
//        items.add("Sleep");
//        checklist.setItemList(items);
//        checklist.display();
//    }
//}

//package com.example.lab03;
//
//import android.content.Intent;
//import android.os.Bundle;
//import android.view.View;
//import android.widget.Button;
//
//import androidx.activity.EdgeToEdge;
//import androidx.appcompat.app.AppCompatActivity;
//import androidx.core.graphics.Insets;
//import androidx.core.view.ViewCompat;
//import androidx.core.view.WindowInsetsCompat;
//
//public class MainActivity extends AppCompatActivity {
//   // Button aboutMeButton;
//
//
//    @Override
//    protected void onCreate(Bundle savedInstanceState) {
//        super.onCreate(savedInstanceState);
//        EdgeToEdge.enable(this);
//        setContentView(R.layout.activity_main);
//        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
//            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
//            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
//            return insets;
//        });
//
//
////        Note note1 = new Note();
////        Note noteToKim = new Note();
////
////        note1.title = "MyDay";
////        note1.context = "I Have a good day , I very happy.";
////        note1.createdDate = "18/07/2025";
////        note1.getSummary();
////        noteToKim.title = "How are you Kim";
////        noteToKim.context = "How are you Kim? , You Okay?";
////        noteToKim.createdDate = "19/07/2025";
////        noteToKim.getSummary();
//
//
//
//
//
//
//
//
////        aboutMeButton = findViewById(R.id.button); //event source
////        aboutMeButton.setOnClickListener(new View.OnClickListener() {
////            @Override
////            public void onClick(View view) { //event handler
////                  //do some thing
////                System.out.println("Click");
////                Intent aboutMeAct = new Intent(getApplicationContext(),AboutMeActivity.class);
////                startActivity(aboutMeAct);
////
////            }
////        });
//
//
//   // public static void main(String[] args) {
////        Note noteA = new Note();
////        Note noteTonott = new Note();
////
////        noteA.title = "Friendly";
////        noteA.context = "My friend invited me to play a game.";
////        noteA.datewrite = "18/07/2025";
////        noteA.getsummary();
////        noteTonott.title = "For NoT";
////        noteTonott.context ="Hey nott you want to join party";
////        noteTonott.datewrite = "15/05/2024";
////        noteTonott.getsummary();
//
//   //     TextNote textNote1 = new TextNote();
//   //     textNote1.title = "OOP homework";
//       //textNote1.textContent = "classroom";
//    //    textNote1.setTextContent("Lab4 Google classroom");
//     //   textNote1.createDate = "09 June 2025";
//    //    textNote1.display();
//
//
//
//
////        User user1 = new User();
////        User user2 = new User();
////
////        user1.fullname = "john";
////        user1.email = "smithcampus@gmail.com";
////        user1.age = 34;
////        user1.dateLogin = "05/01/2001";
////        user1. Login();
////        user1. print();
////        user1.Logout();
////
////        user2.fullname = "Tony";
////        user2.email = "GruTTony@gmail.com";
////        user2.age = 23;
////        user2.dateLogin = "25/09/2020";
////        user2. Login();
////        user2. print();
////        user2. Logout();
////
////    }
////}