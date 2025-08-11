package com.example.newsapp;

import android.Manifest;
import android.annotation.SuppressLint;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class AddNewsActivity extends AppCompatActivity {
    Button submit;

    EditText titleEt,con;
    DBHelper db;
    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_view);

        submit=findViewById(R.id.btnSubmit);
        titleEt = findViewById(R.id.ettitle);
        con = findViewById(R.id.etcon);
        db = new DBHelper(this);
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) { // Android 13+
            if (ContextCompat.checkSelfPermission(this, Manifest.permission.POST_NOTIFICATIONS)
                    != PackageManager.PERMISSION_GRANTED) {
                ActivityCompat.requestPermissions(this,
                        new String[]{Manifest.permission.POST_NOTIFICATIONS},
                        100);
            }
        }

        submit.setOnClickListener(v -> {
            String title = titleEt.getText().toString();
            String content = con.getText().toString();
            if (db.inserNews(title,content)){
                NotificationHelper.showNotification(this,"check our latest news",title);
                Log.d("AddNewsActivity","Notification send");

                Toast.makeText(this, "News addded succesfully", Toast.LENGTH_SHORT).show();
            finish();
                Log.d("MainActivity","Back to MainActivity");

            }
              else {
                Toast.makeText(this, "Error", Toast.LENGTH_SHORT).show();

            }
        });
    }
}