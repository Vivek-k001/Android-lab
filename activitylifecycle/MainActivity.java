package com.example.views;

import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    TextView tv;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        tv = findViewById(R.id.textView);
        tv.setText("onCreate()");
    }

    @Override
    protected void onStart() {
        super.onStart();
        tv.append("\nonStart()");
    }

    @Override
    protected void onResume() {
        super.onResume();
        tv.append("\nonResume()");
    }

    @Override
    protected void onPause() {
        super.onPause();
        tv.append("\nonPause()");
    }

    @Override
    protected void onStop() {
        super.onStop();
        tv.append("\nonStop()");
    }

    @Override
    protected void onRestart() {
        super.onRestart();
        tv.append("\nonRestart()");
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        tv.append("\nonDestroy()");
    }
}
