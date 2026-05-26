package com.example.bharat_ecab_user;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.widget.NestedScrollView;


import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;

import org.json.JSONException;
import org.json.JSONObject;

import java.util.HashMap;
import java.util.Map;

public class Create_New_Account_Png extends AppCompatActivity {

    TextView create_btn_registration;

    EditText enter_name_registration,enter_email_registration,enter_address_registration,enter_pin_registration;

    CheckBox checkbox;

    ProgressBar registration_progress_bar;

    String get_mob;

    String checked="";

    NestedScrollView scl_registration;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_create_new_account_png);

        create_btn_registration=findViewById(R.id.create_btn_registration);
        enter_pin_registration=findViewById(R.id.enter_pin_registration);
        enter_address_registration=findViewById(R.id.enter_address_registration);
        enter_email_registration=findViewById(R.id.enter_email_registration);
        enter_name_registration=findViewById(R.id.enter_name_registration);
        registration_progress_bar=findViewById(R.id.registration_progress_bar);
        scl_registration=findViewById(R.id.scl_registration);
        checkbox=findViewById(R.id.checkbox);
        get_mob=getIntent().getStringExtra("mob");
        checkbox.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                checked="1";
            }
        });
        setCreate_btn_registration();
    }
    void setCreate_btn_registration(){
        create_btn_registration.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String get_name=enter_name_registration.getText().toString();
                String get_email=enter_email_registration.getText().toString();
                String get_address=enter_address_registration.getText().toString();
                String get_pin=enter_pin_registration.getText().toString();

                if (get_name.isEmpty()||get_address.isEmpty()||get_email.isEmpty()||get_pin.isEmpty()){
                    Toast.makeText(Create_New_Account_Png.this, "Please fill all required fields", Toast.LENGTH_SHORT).show();
                } else if (get_pin.length()<6||get_pin.length()>6) {
                    Toast.makeText(Create_New_Account_Png.this, "Please enter valid pin code", Toast.LENGTH_SHORT).show();
                } else if (checked.equals("")) {
                    Toast.makeText(Create_New_Account_Png.this, "Please clear your Terms & Condition and Privacy Policies", Toast.LENGTH_SHORT).show();
                }else {
                    scl_registration.setVisibility(View.GONE);
                    registration_progress_bar.setVisibility(View.VISIBLE);
                    RequestQueue requestQueue= Volley.newRequestQueue(getApplicationContext());
                    StringRequest stringRequest=new StringRequest(Request.Method.POST,Veriables.url+"signup", new Response.Listener<String>() {
                        @Override
                        public void onResponse(String response) {
                            try {
                                JSONObject jsonObject=new JSONObject(response);
                                Log.d("kiwejb",response);
                                String get_status=jsonObject.getString("status");
                                if (get_status.equals("200")){
                                    scl_registration.setVisibility(View.VISIBLE);
                                    registration_progress_bar.setVisibility(View.GONE);
                                    startActivity(new Intent(getApplicationContext(), Allow_Location_Png.class));
                                    String get_idid=jsonObject.getString("userId");
                                    SharedPreferences sharedPreferences = getSharedPreferences("UserPrefs", MODE_PRIVATE);
                                    SharedPreferences.Editor editor = sharedPreferences.edit();
                                    editor.putString("userId",get_idid);
                                    editor.apply();
                                    finishAffinity();
                                    Toast.makeText(Create_New_Account_Png.this, "Account created successfully", Toast.LENGTH_SHORT).show();
                                }else {
                                    scl_registration.setVisibility(View.VISIBLE);
                                    registration_progress_bar.setVisibility(View.GONE);
                                }
                            } catch (JSONException e) {
                                e.printStackTrace();
                            }
                        }
                    }, new Response.ErrorListener() {
                        @Override
                        public void onErrorResponse(VolleyError error) {
                        }
                    }){
                        @Nullable
                        @Override
                        protected Map<String, String> getParams() {
                            Map<String,String> params=new HashMap<>();
                            params.put("mobile",get_mob);
                            params.put("name",get_name);
                            params.put("email",get_email);
                            params.put("address",get_address);
                            params.put("pincode",get_pin);
                            return params;
                        }
                    };requestQueue.add(stringRequest);
                }
            }
        });
    }
}