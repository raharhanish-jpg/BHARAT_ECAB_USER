package com.example.bharat_ecab_user;

import static android.content.Context.MODE_PRIVATE;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.graphics.Typeface;
import android.os.Bundle;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.core.widget.NestedScrollView;
import androidx.fragment.app.Fragment;

import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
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

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;


public class ProfileFragment extends Fragment {

    ImageView profile_image,update_profile;

    TextView get_name_profile,get_email_profile,get_mobile_profile,get_address_profile,delete_account_btn;

    String userId;

    ProgressBar profile_progress_bar;

    NestedScrollView scl_profile;


    @SuppressLint("MissingInflatedId")
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View view= inflater.inflate(R.layout.fragment_profile, container, false);

        profile_image=view.findViewById(R.id.profile_image);
        get_name_profile=view.findViewById(R.id.get_name_profile);
        get_email_profile=view.findViewById(R.id.get_email_profile);
        delete_account_btn=view.findViewById(R.id.delete_account_btn);
        get_mobile_profile=view.findViewById(R.id.get_mobile_profile);
        scl_profile=view.findViewById(R.id.scl_profile);
        update_profile=view.findViewById(R.id.update_profile);
        profile_progress_bar=view.findViewById(R.id.profile_progress_bar);
        get_address_profile=view.findViewById(R.id.get_address_profile);
        SharedPreferences sharedPreferences;
        if (getActivity() != null) {
            sharedPreferences = getActivity().getSharedPreferences("UserPrefs", Context.MODE_PRIVATE);
            userId = sharedPreferences.getString("userId", null);
            // Use userId as needed
        }
        update_profile.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(getContext(),Edit_Profile_Png.class));
            }
        });
        delete_account_btn.setOnClickListener(v -> {
            AlertDialog.Builder builder = new AlertDialog.Builder(requireContext());

            TextView title = new TextView(requireContext());
            title.setText("Are you sure? You want to delete your account?");
            title.setTextSize(13);
            title.setPadding(50, 40, 50, 40);
            title.setTextColor(Color.BLACK);

            builder.setCustomTitle(title);
            builder.setPositiveButton("YES", null);
            builder.setNegativeButton("NO", (dialog, which) -> dialog.dismiss());

            AlertDialog dialog = builder.create();
            dialog.show();
            Button yesBtn = dialog.getButton(AlertDialog.BUTTON_POSITIVE);
            Button noBtn = dialog.getButton(AlertDialog.BUTTON_NEGATIVE);

            yesBtn.setTextColor(Color.BLACK);
            yesBtn.setTypeface(null, Typeface.BOLD);
            noBtn.setTextColor(Color.BLACK);
            noBtn.setTypeface(null, Typeface.BOLD);

            yesBtn.setOnClickListener(view1 -> {

                // Show loader
                scl_profile.setVisibility(View.GONE);
                profile_progress_bar.setVisibility(View.VISIBLE);

                RequestQueue requestQueue1 = Volley.newRequestQueue(requireContext());
                String url = Veriables.url + "deleteUser";

                StringRequest stringRequest1 = new StringRequest(Request.Method.POST, url, response1 -> {
                    try {
                        Log.d("DELETE_USER", response1);
                        JSONObject jsonObject1 = new JSONObject(response1);
                        String get_sts1 = jsonObject1.getString("status");

                        if (get_sts1.equals("200")) {
                            Toast.makeText(requireContext(), "Account deleted successfully", Toast.LENGTH_SHORT).show();
                            SharedPreferences sharedPreferences1 = requireActivity().getSharedPreferences("UserPrefs", Context.MODE_PRIVATE);
                            SharedPreferences.Editor editor = sharedPreferences1.edit();
                            editor.clear();
                            editor.apply();
                            // First dismiss dialog and loader
                            dialog.dismiss();
                            profile_progress_bar.setVisibility(View.GONE);
                            // ✅ Switch to Login safely
                            if (isAdded()) {
                                Intent intent = new Intent(requireActivity(), Register_SignUp_png.class);
                                intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                                startActivity(intent);
                                requireActivity().runOnUiThread(() -> requireActivity().finish());
                            }
                        } else {
                            Toast.makeText(requireContext(), "Failed to delete account", Toast.LENGTH_SHORT).show();
                            profile_progress_bar.setVisibility(View.GONE);
                        }
                    } catch (JSONException e) {
                        e.printStackTrace();
                        Toast.makeText(requireContext(), "Parsing error", Toast.LENGTH_SHORT).show();
                        profile_progress_bar.setVisibility(View.GONE);
                    }
                }, error -> {
                    Toast.makeText(requireContext(), "Network error: " + error.getMessage(), Toast.LENGTH_SHORT).show();
                    profile_progress_bar.setVisibility(View.GONE);
                }) {
                    @Nullable
                    @Override
                    protected Map<String, String> getParams() {
                        Map<String, String> params = new HashMap<>();
                        params.put("id", userId);
                        return params;
                    }
                };

                requestQueue1.add(stringRequest1);
            });
        });


        get_tablle_data();
        return view;
    }

    @Override
    public void onResume() {
        super.onResume();
        get_tablle_data();
    }

    void get_tablle_data(){

        Context context = getContext();
        if (context == null) return;

        RequestQueue requestQueue = Volley.newRequestQueue(context);
        StringRequest stringRequest=new StringRequest(Request.Method.POST, Veriables.url + "getTableData", new Response.Listener<String>() {
            @Override
            public void onResponse(String response) {

                try {
                    JSONObject jsonObject=new JSONObject(response);

                    String get_sts=jsonObject.getString("status");

                    if (get_sts.equals("200")){
                        scl_profile.setVisibility(View.VISIBLE);
                        profile_progress_bar.setVisibility(View.GONE);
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
                                profile_image.setImageResource(R.drawable.profile);
                            }else {
                                Glide.with(getContext()).load(url).into(profile_image);
                                profile_image.setOnClickListener(new View.OnClickListener() {
                                    @Override
                                    public void onClick(View v) {
                                        Intent intent=new Intent(getContext(),Full_Image_Png.class);
                                        intent.putExtra("value_image",get_profileImage);
                                        startActivity(intent);
                                    }
                                });
                            }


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
}