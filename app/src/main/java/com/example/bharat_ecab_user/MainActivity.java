package com.example.bharat_ecab_user;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Handler;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
                SharedPreferences sharedPreferences = getSharedPreferences("UserPrefs", MODE_PRIVATE);
                String userId = sharedPreferences.getString("userId",null);

                if (userId==null) {
                    startActivity(new Intent(getApplicationContext(), Register_SignUp_png.class));
                } else {
                    startActivity(new Intent(getApplicationContext(), Allow_Location_Png.class));
                }

                finish();
            }
        }, 2000);
    }
}