package com.example.bharat_ecab_user;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.webkit.WebView;
import android.widget.ImageView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Terms extends AppCompatActivity {

    WebView web_view;
    ImageView  back_press;
    String get;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_terms);

        web_view=findViewById(R.id.web_view);
        get=getIntent().getStringExtra("value");
        back_press=findViewById(R.id.back_press);
        back_press.setOnClickListener(v->onBackPressed());
        web_view.setWebViewClient(new android.webkit.WebViewClient());
        web_view.getSettings().setJavaScriptEnabled(true); // optional, agar page JS use karta hai

        if (get.equals("Terms")) {
            web_view.loadUrl(Veriables.terms);
        } else if (get.equals("Privacy")) {
            web_view.loadUrl(Veriables.privacy);
        }else {
            web_view.loadUrl(Veriables.cancel);
        }

    }
}