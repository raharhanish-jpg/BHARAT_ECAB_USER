package com.example.bharat_ecab_user;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.util.Log;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;
import com.chaos.view.PinView;

import org.json.JSONException;
import org.json.JSONObject;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;

public class OTP_Png extends AppCompatActivity {

    TextView login_btn_otp,timer,send_again_btn;

    String get_otp;

    PinView otppin;
    String get_mb;

    CountDownTimer countDownTimer;
    String mthd;
    String user;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_otp_png);

        login_btn_otp=findViewById(R.id.login_btn_otp);
        otppin=findViewById(R.id.otppin);
        timer=findViewById(R.id.timer);
        send_again_btn=findViewById(R.id.send_again_btn);
        get_otp=getIntent().getStringExtra("otp");
        get_mb=getIntent().getStringExtra("mob");
        mthd=getIntent().getStringExtra("method");
        if (mthd.equals("login")){
            user=getIntent().getStringExtra("userId");
        }

        setLogin_btn_otp();
        setSendAgain();
        startTimer();
    }
    void setLogin_btn_otp(){

        login_btn_otp.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String otp=otppin.getText().toString();
                if (otp.isEmpty()){
                    Toast.makeText(OTP_Png.this, "Please enter your OTP", Toast.LENGTH_SHORT).show();
                } else if (!otp.equals(get_otp)) {
                    Toast.makeText(OTP_Png.this, "Please enter valid OTP", Toast.LENGTH_SHORT).show();
                }else {
                    if (mthd.equals("login")){
                        startActivity(new Intent(getApplicationContext(), Allow_Location_Png.class));
                        SharedPreferences sharedPreferences = getSharedPreferences("UserPrefs", MODE_PRIVATE);
                        SharedPreferences.Editor editor = sharedPreferences.edit();
                        editor.putString("userId",user);
                        editor.apply();
                        finishAffinity();
                    } else {
                        Intent intent=new Intent(getApplicationContext(), Create_New_Account_Png.class);
                        intent.putExtra("mob",get_mb);
                        startActivity(intent);
                    }

                }
            }
        });

    }

    private void startTimer() {
        countDownTimer = new CountDownTimer(60000, 1000) {
            @Override
            public void onTick(long millisUntilFinished) {
                String time = String.format("%02d:%02d",
                        TimeUnit.MILLISECONDS.toMinutes(millisUntilFinished),
                        TimeUnit.MILLISECONDS.toSeconds(millisUntilFinished) -
                                TimeUnit.MINUTES.toSeconds(TimeUnit.MILLISECONDS.toMinutes(millisUntilFinished)));
                timer.setText(time);
            }

            @Override
            public void onFinish() {
                timer.setText("00:00");
                send_again_btn.setVisibility(View.VISIBLE);
            }
        }.start();
    }

    void setSendAgain(){

        send_again_btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                send_again_btn.setClickable(false);
                if (mthd.equals("login")){
                    RequestQueue requestQueue = Volley.newRequestQueue(getApplicationContext());
                    StringRequest stringRequest = new StringRequest(Request.Method.POST, Veriables.url + "sendOtpLogin", new Response.Listener<String>() {
                        @Override
                        public void onResponse(String response) {

                            try {
                                JSONObject jsonObject = new JSONObject(response);

                                Log.d("kiwejb", response);

                                String get_status = jsonObject.getString("status");

                                if (get_status.equals("200")) {
                                    get_otp = jsonObject.getString("otp");
                                    send_again_btn.setVisibility(View.GONE);
                                    startTimer();
                                } else {
                                    String get_msz = jsonObject.getString("message");
                                    Toast.makeText(OTP_Png.this, get_msz + "", Toast.LENGTH_SHORT).show();
                                }

                            } catch (JSONException e) {
                                e.printStackTrace();
                            }

                        }
                    }, new Response.ErrorListener() {
                        @Override
                        public void onErrorResponse(VolleyError error) {

                        }
                    }) {
                        @Nullable
                        @Override
                        protected Map<String, String> getParams() {
                            Map<String, String> params = new HashMap<>();
                            params.put("mobile", get_mb);
                            return params;
                        }
                    };
                    requestQueue.add(stringRequest);
                } else {
                    RequestQueue requestQueue = Volley.newRequestQueue(getApplicationContext());
                    StringRequest stringRequest = new StringRequest(Request.Method.POST, Veriables.url + "sendOtp", new Response.Listener<String>() {
                        @Override
                        public void onResponse(String response) {

                            try {
                                JSONObject jsonObject = new JSONObject(response);

                                Log.d("kiwejb", response);

                                String get_status = jsonObject.getString("status");

                                if (get_status.equals("200")) {
                                    get_otp = jsonObject.getString("otp");
                                    send_again_btn.setVisibility(View.GONE);
                                    startTimer();
                                } else {
                                    String get_msz = jsonObject.getString("message");
                                    Toast.makeText(OTP_Png.this, get_msz + "", Toast.LENGTH_SHORT).show();
                                }

                            } catch (JSONException e) {
                                e.printStackTrace();
                            }

                        }
                    }, new Response.ErrorListener() {
                        @Override
                        public void onErrorResponse(VolleyError error) {

                        }
                    }) {
                        @Nullable
                        @Override
                        protected Map<String, String> getParams() {
                            Map<String, String> params = new HashMap<>();
                            params.put("mobile", get_mb);
                            return params;
                        }
                    };
                    requestQueue.add(stringRequest);
                }

            }
        });

    }
}