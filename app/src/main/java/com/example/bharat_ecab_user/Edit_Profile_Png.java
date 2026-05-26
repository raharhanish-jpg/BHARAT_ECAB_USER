package com.example.bharat_ecab_user;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.widget.NestedScrollView;

import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;
import com.bumptech.glide.Glide;
import com.github.dhaval2404.imagepicker.ImagePicker;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.HashMap;
import java.util.Map;

public class Edit_Profile_Png extends AppCompatActivity {

    String userId;
    EditText get_name_profile,get_email_profile,get_address_profile;
    TextView update_profile_btn,get_mobile_profile;
    ImageView back_press,profileee_image_update;
    ProgressBar profile_update_progress_bar;
    NestedScrollView scl_update_profile;
    String ph2;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_edit_profile_png);

        SharedPreferences sharedPreferences =getSharedPreferences("UserPrefs", MODE_PRIVATE);
        userId = sharedPreferences.getString("userId",null);
        back_press=findViewById(R.id.back_press);
        get_address_profile=findViewById(R.id.get_address_profile_update);
        scl_update_profile=findViewById(R.id.scl_update_profile);
        get_email_profile=findViewById(R.id.get_email_profile_update);
        get_name_profile=findViewById(R.id.get_name_profile_update);
        update_profile_btn=findViewById(R.id.update_profile_btn);
        get_mobile_profile=findViewById(R.id.get_mobile_profile_update);
        profileee_image_update=findViewById(R.id.profileee_image_update);
        profile_update_progress_bar=findViewById(R.id.profile_update_progress_bar);
        back_press.setOnClickListener(v->onBackPressed());
        profileee_image_update.setOnClickListener(v->pickImage());
        get_tablle_data();

    }

    void get_tablle_data(){

        RequestQueue requestQueue= Volley.newRequestQueue(getApplicationContext());
        StringRequest stringRequest=new StringRequest(Request.Method.POST, Veriables.url + "getTableData", new Response.Listener<String>() {
            @Override
            public void onResponse(String response) {

                try {
                    JSONObject jsonObject=new JSONObject(response);

                    String get_sts=jsonObject.getString("status");

                    if (get_sts.equals("200")){
                        profile_update_progress_bar.setVisibility(View.GONE);
                        scl_update_profile.setVisibility(View.VISIBLE);
                        String get_msz=jsonObject.getString("message");

                        JSONArray jsonArray=new JSONArray(get_msz);
                        for (int vl=0;jsonArray.length()>vl;vl++){

                            JSONObject jsonObject1=jsonArray.getJSONObject(vl);
                            String get_name=jsonObject1.getString("name");
                            String get_email=jsonObject1.getString("email");
                            String get_mobile=jsonObject1.getString("mobile");
                            String get_address=jsonObject1.getString("address");
                            String get_profileImage=jsonObject1.getString("profileimage");
                            get_name_profile.setText(get_name);
                            get_email_profile.setText(get_email);
                            get_mobile_profile.setText(get_mobile);
                            get_address_profile.setText(get_address);
                            String url=Veriables.url_img+get_profileImage;
                            if (get_profileImage.equals("null")||get_profileImage==null){
                                profileee_image_update.setImageResource(R.drawable.profile);
                            }else {
                                Glide.with(getApplicationContext()).load(url).into(profileee_image_update);
                            }


                            update_profile_btn.setOnClickListener(new View.OnClickListener() {
                                @Override
                                public void onClick(View v) {
                                    String get_nm=get_name_profile.getText().toString();
                                    String get_em=get_email_profile.getText().toString();
                                    String get_ad=get_address_profile.getText().toString();

                                    if (get_nm.isEmpty()||get_em.isEmpty()||get_ad.isEmpty()){
                                        Toast.makeText(Edit_Profile_Png.this, "Please fill all fields", Toast.LENGTH_SHORT).show();
                                    }else {
                                        profile_update_progress_bar.setVisibility(View.VISIBLE);
                                        scl_update_profile.setVisibility(View.GONE);
                                        RequestQueue requestQueue1=Volley.newRequestQueue(getApplicationContext());
                                        StringRequest stringRequest1=new StringRequest(Request.Method.POST, Veriables.url + "insertUpdate", new Response.Listener<String>() {
                                            @Override
                                            public void onResponse(String response) {
                                                try {
                                                    JSONObject jsonObject2=new JSONObject(response);

                                                    Log.d("jbcbocbojcjb",response);

                                                    String get_sts=jsonObject2.getString("status");
                                                    if (get_sts.equals("200")){
                                                        profile_update_progress_bar.setVisibility(View.GONE);
                                                        profile_update_progress_bar.setVisibility(View.VISIBLE);
                                                        Toast.makeText(Edit_Profile_Png.this, "Profile updated!", Toast.LENGTH_SHORT).show();
                                                        onBackPressed();
                                                    }else {
                                                        profile_update_progress_bar.setVisibility(View.GONE);
                                                        profile_update_progress_bar.setVisibility(View.VISIBLE);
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
                                            protected Map<String, String> getParams()  {
                                                Map<String,String> params=new HashMap<>();
                                                params.put("name",get_nm);
                                                params.put("email",get_em);
                                                params.put("address",get_ad);

                                                if (ph2 != null && !ph2.isEmpty()) {
                                                    params.put("profileimage", ph2);
                                                }

                                                params.put("id",userId);
                                                params.put("tableName","user");
                                                params.put("act","edit");
                                                return params;
                                            }
                                        };requestQueue1.add(stringRequest1);

                                    }

                                }
                            });
                        }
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
            protected Map<String, String> getParams()  {
                Map<String,String> params=new HashMap<>();
                params.put("id",userId);
                params.put("tableName","user");
                return params;
            }
        };requestQueue.add(stringRequest);

    }

    private void pickImage() {
        ImagePicker.with(this)
                .crop()
                .compress(1024)
                .maxResultSize(1080, 1080)
                .start(1);
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (resultCode == RESULT_OK && data != null) {
            // Get the image URI
            Uri fileUri = data.getData();

            // Set the image to the corresponding ImageView
            if (requestCode == 1) {
                profileee_image_update.setImageURI(fileUri);
                ph2 = Image_Picker.convertImageToBase64(this, fileUri);
            }
        } else if (resultCode == ImagePicker.RESULT_ERROR) {
            Toast.makeText(this, ImagePicker.getError(data), Toast.LENGTH_SHORT).show();
        } else {
            Toast.makeText(this, "Task Cancelled", Toast.LENGTH_SHORT).show();
        }
    }

}