package com.example.views;

import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private void showLifecycle(String message) {
        Toast.makeText(
                getApplicationContext(),
                message,
                Toast.LENGTH_SHORT
        ).show();
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        showLifecycle("onCreate()");
    }

    @Override
    protected void onStart() {
        super.onStart();

        showLifecycle("onStart()");
    }

    @Override
    protected void onResume() {
        super.onResume();

        showLifecycle("onResume()");
    }

    @Override
    protected void onPause() {
        super.onPause();

        showLifecycle("onPause()");
    }

    @Override
    protected void onStop() {
        super.onStop();

        showLifecycle("onStop()");
    }

    @Override
    protected void onRestart() {
        super.onRestart();

        showLifecycle("onRestart()");
    }

    @Override
    protected void onDestroy() {
        showLifecycle("onDestroy()");

        super.onDestroy();
    }
}
