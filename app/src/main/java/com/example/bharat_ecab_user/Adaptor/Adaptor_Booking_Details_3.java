package com.example.bharat_ecab_user.Adaptor;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.RatingBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;
import com.example.bharat_ecab_user.Model.Model_Booking_Details3;
import com.example.bharat_ecab_user.R;
import com.example.bharat_ecab_user.Veriables;
import com.example.bharat_ecab_user.View_More_Png_Booking_Sechuduel;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

public class Adaptor_Booking_Details_3 extends RecyclerView.Adapter<Adaptor_Booking_Details_3.holder> {

    ArrayList<Model_Booking_Details3> arrayList;

    Activity context;

    public Adaptor_Booking_Details_3(ArrayList<Model_Booking_Details3> arrayList, Activity context) {
        this.arrayList = arrayList;
        Collections.reverse(arrayList);
        this.context = context;
    }

    @NonNull
    @Override
    public Adaptor_Booking_Details_3.holder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        View view= LayoutInflater.from(context).inflate(R.layout.layout_booking_details3,parent,false);

        return new holder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull Adaptor_Booking_Details_3.holder holder, @SuppressLint("RecyclerView") int position) {

        holder.text.setText(arrayList.get(position).getText());
        holder.text1.setText(arrayList.get(position).getText1());
        holder.text2.setText(arrayList.get(position).getText2());
        holder.text3.setText(arrayList.get(position).getText3());

        if (arrayList.get(position).getValue().equals("History")){
            holder.rate_driver_btn.setVisibility(View.VISIBLE);

            RequestQueue requestQueue= Volley.newRequestQueue(context);
            StringRequest stringRequest=new StringRequest(Request.Method.POST, Veriables.url + "getTableData", new Response.Listener<String>() {
                @Override
                public void onResponse(String response) {

                    try {
                        JSONObject jsonObject=new JSONObject(response);

                        String get_sts=jsonObject.getString("status");

                        if (get_sts.equals("200")){
                            String get_msz=jsonObject.getString("message");

                            boolean isMatchFound = false;

                            JSONArray jsonArray=new JSONArray(get_msz);
                            for (int vl = 0; vl < jsonArray.length(); vl++) {
                                JSONObject jsonObject1 = jsonArray.getJSONObject(vl);

                                String forBooking = jsonObject1.getString("forBooking");

                                if (arrayList.get(position).getBooking_id().equals(forBooking)) {
                                    isMatchFound = true;
                                    break;
                                }

                            }
                            if (isMatchFound) {
                                holder.rate_driver_btn.setText("Review Submitted");
                                 // Match mila to button chhupao
                            } else {

                                holder.rate_driver_btn.setText("Rate Driver");
                                 // Match nahi mila to dikhayo
                                holder.rate_driver_btn.setOnClickListener(new View.OnClickListener() {
                                    @Override
                                    public void onClick(View v) {
                                        Dialog dialog = new Dialog(context);
                                        dialog.setContentView(R.layout.rating);
                                        dialog.getWindow().setBackgroundDrawableResource(android.R.color.transparent);

                                        // ID Find karo
                                        RatingBar ratingBar = dialog.findViewById(R.id.rating_product_give);
                                        EditText editText = dialog.findViewById(R.id.edit_text_ratings);
                                        TextView notNow = dialog.findViewById(R.id.rate_not_now);
                                        TextView ok = dialog.findViewById(R.id.rate_ok);

                                        // Not Now click
                                        notNow.setOnClickListener(new View.OnClickListener() {
                                            @Override
                                            public void onClick(View v) {
                                                dialog.dismiss();
                                            }
                                        });

                                        // OK click
                                        ok.setOnClickListener(new View.OnClickListener() {
                                            @Override
                                            public void onClick(View v) {
                                                float rating = ratingBar.getRating();
                                                String ratingValue = Float.toString(rating);
                                                String feedback = editText.getText().toString().trim();
                                                String currentDateTime = new SimpleDateFormat("dd-MM-yyyy hh:mm a", Locale.getDefault()).format(new Date());

                                                if (feedback.isEmpty()){
                                                    Toast.makeText(context, "Please write some feedback!", Toast.LENGTH_SHORT).show();
                                                } else if (ratingValue.equals("0.0")) {
                                                    Toast.makeText(context, "Give us star rating!", Toast.LENGTH_SHORT).show();
                                                } else {



                                                    RequestQueue requestQueue= Volley.newRequestQueue(context);
                                                    StringRequest stringRequest=new StringRequest(Request.Method.POST, Veriables.url + "insertUpdate", new Response.Listener<String>() {
                                                        @Override
                                                        public void onResponse(String response) {
                                                            Log.d("iecb3iocb3i3eb3icb3eiucb",response);

                                                            try {
                                                                JSONObject jsonObject=new JSONObject(response);

                                                                String get_sts=jsonObject.getString("status");

                                                                if (get_sts.equals("200")){
                                                                    dialog.dismiss();
                                                                    holder.rate_driver_btn.setVisibility(View.GONE);
                                                                    Toast.makeText(context, "Review submitted!", Toast.LENGTH_SHORT).show();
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
                                                            params.put("tableName","driverReview");
                                                            params.put("act","add");
                                                            params.put("star",ratingValue);
                                                            params.put("reviewDetail",feedback);
                                                            params.put("forBooking",arrayList.get(position).getBooking_id());
                                                            params.put("createdAt",currentDateTime);
                                                            params.put("driverId",arrayList.get(position).getDriverId());
                                                            return params;
                                                        }
                                                    };requestQueue.add(stringRequest);

                                                }


                                            }
                                        });

                                        dialog.show();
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
                    params.put("tableName","driverReview");
                    return params;
                }
            };requestQueue.add(stringRequest);



        } else if (arrayList.get(position).getValue().equals("Cancel")) {
            holder.rate_driver_btn.setVisibility(View.GONE);
        }


        if (arrayList.get(position).getBooking_status().equals("4")){
            holder.text4.setVisibility(View.VISIBLE);
            holder.text3.setVisibility(View.GONE);
        }else {

            holder.text4.setVisibility(View.GONE);
            holder.text3.setVisibility(View.VISIBLE);
        }

        holder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent=new Intent(context, View_More_Png_Booking_Sechuduel.class);
                intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                intent.putExtra("booking_id",arrayList.get(position).getBooking_id());
                if (arrayList.get(position).getValue().equals("Cancel")){
                    intent.putExtra("value", "Cancel");
                }else {
                    intent.putExtra("value", "history");
                }

                context.startActivity(intent);
            }
        });

    }

    @Override
    public int getItemCount() {
        return arrayList.size();
    }

    public class holder extends RecyclerView.ViewHolder {

        TextView text,text1,text2,text3,text4,rate_driver_btn;

        public holder(@NonNull View itemView) {
            super(itemView);

            text=itemView.findViewById(R.id.text_layout_booking_details3);
            text1=itemView.findViewById(R.id.text1_layout_booking_details3);
            text2=itemView.findViewById(R.id.text2_layout_booking_details3);
            rate_driver_btn=itemView.findViewById(R.id.rate_driver_btn);
            text3=itemView.findViewById(R.id.text3_layout_booking_details3);
            text4=itemView.findViewById(R.id.text4_layout_booking_details3);

        }
    }
}
