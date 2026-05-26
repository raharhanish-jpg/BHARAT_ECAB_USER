package com.example.bharat_ecab_user;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class Register_SignUp_png extends AppCompatActivity {

    TextView sign_up_btn,registration_btn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register_sign_up_png);

        sign_up_btn=findViewById(R.id.sign_up_btn);
        registration_btn=findViewById(R.id.registration_btn);
        sign_up_btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String get_signup_txt=sign_up_btn.getText().toString();
                Intent intent=new Intent(getApplicationContext(), Login_Png.class);
                intent.putExtra("text_name",get_signup_txt);
                startActivity(intent);
            }
        });
        registration_btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String get_rigs_txt=registration_btn.getText().toString();
                Intent intent=new Intent(getApplicationContext(), Login_Png.class);
                intent.putExtra("text_name",get_rigs_txt);
                startActivity(intent);
            }
        });
    }
}