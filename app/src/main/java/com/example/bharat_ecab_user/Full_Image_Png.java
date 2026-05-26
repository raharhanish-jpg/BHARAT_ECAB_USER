package com.example.bharat_ecab_user;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.widget.ImageView;

import com.bumptech.glide.Glide;

public class Full_Image_Png extends AppCompatActivity {

    ImageView close,get_full_image;

    String value;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_full_image_png);

        close=findViewById(R.id.close);
        get_full_image=findViewById(R.id.get_full_image);
        value=getIntent().getStringExtra("value_image");
        close.setOnClickListener(v->onBackPressed());
        String url=Veriables.url_img+value;
        Glide.with(getApplicationContext()).load(url).into(get_full_image);
    }
}