package com.example.bharat_ecab_user;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.annotation.SuppressLint;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Log;
import android.widget.ImageView;
import android.widget.Toast;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;
import com.example.bharat_ecab_user.Adaptor.Adaptor_Booking_Details;
import com.example.bharat_ecab_user.Adaptor.Adaptor_Booking_Details1;
import com.example.bharat_ecab_user.Adaptor.Adaptor_Booking_Details2;
import com.example.bharat_ecab_user.Adaptor.Adaptor_Booking_Details_3;
import com.example.bharat_ecab_user.Model.Model_Booking_Details;
import com.example.bharat_ecab_user.Model.Model_Booking_Details1;
import com.example.bharat_ecab_user.Model.Model_Booking_Details2;
import com.example.bharat_ecab_user.Model.Model_Booking_Details3;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

public class Booking_Detaills_Png extends AppCompatActivity {
    RecyclerView cycle_booking_details,cycle_booking_details1;
    ArrayList<Model_Booking_Details> arrayList;
    ImageView back_press;
    ArrayList<Model_Booking_Details1> arrayList1;
    ArrayList<Model_Booking_Details2> arrayList2;
    ArrayList<Model_Booking_Details3> arrayList3;
    String userId;

    String get_admin_percent;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_booking_detaills_png);

        cycle_booking_details=findViewById(R.id.cycle_booking_details);
        back_press=findViewById(R.id.back_press);
        cycle_booking_details1=findViewById(R.id.cycle_booking_details1);
        back_press.setOnClickListener(v->onBackPressed());
        SharedPreferences sharedPreferences = getSharedPreferences("UserPrefs", MODE_PRIVATE);
        userId = sharedPreferences.getString("userId",null);


        RequestQueue requestQueue= Volley.newRequestQueue(getApplicationContext());
        StringRequest stringRequest=new StringRequest(com.android.volley.Request.Method.POST, Veriables.url + "getTableData", new com.android.volley.Response.Listener<String>() {
            @Override
            public void onResponse(String response) {

                try {
                    JSONObject jsonObject=new JSONObject(response);

                    String get_sts=jsonObject.getString("status");

                    Log.d("",response);

                    if (get_sts.equals("200")){
                        String get_msz=jsonObject.getString("message");

                        JSONArray jsonArray=new JSONArray(get_msz);
                        for (int vl=0;jsonArray.length()>vl;vl++){

                            JSONObject jsonObject1=jsonArray.getJSONObject(vl);
                            get_admin_percent=jsonObject1.getString("driverPercent");

                        }

                        setCycle_home(get_admin_percent);

                    }

                } catch (JSONException e) {
                    e.printStackTrace();
                }
            }
        }, new com.android.volley.Response.ErrorListener() {
            @Override
            public void onErrorResponse(VolleyError error) {

            }
        }){
            @Nullable
            @Override
            protected Map<String, String> getParams()  {
                Map<String,String> params=new HashMap<>();
                params.put("tableName","kmsettings");
                return params;
            }
        };requestQueue.add(stringRequest);


    }

    void setCycle_home(String get_admin_percent){
        cycle_booking_details.setLayoutManager(new LinearLayoutManager(getApplicationContext(),RecyclerView.HORIZONTAL,false));
        arrayList=new ArrayList<>();
        arrayList.add(new Model_Booking_Details("Schedule"));
        arrayList.add(new Model_Booking_Details("Ongoing"));
        arrayList.add(new Model_Booking_Details("History"));
        arrayList.add(new Model_Booking_Details("Cancel"));

        Adaptor_Booking_Details adaptor = new Adaptor_Booking_Details(arrayList, this, new Adaptor_Booking_Details.OnHomeItemClickListener() {
            @Override
            public void onHomeItemClick(int position, String text) {
                if (text.equals("Schedule")) {
                    setCycle_booking_details1(get_admin_percent);
                } else if (text.equals("Ongoing")) {
                    setCycle_booking_details2(get_admin_percent);
                } else if (text.equals("History")) {
                    setCycle_booking_details3(get_admin_percent);
                } else if (text.equals("Cancel")) {
                    setCycle_booking_details31(get_admin_percent);
                }
            }
        });
        cycle_booking_details.setAdapter(adaptor);

        if (!arrayList.isEmpty()) {
            String defaultText = arrayList.get(0).getText();
            if (defaultText.equals("Schedule")) {
                setCycle_booking_details1(get_admin_percent);
            } else if (defaultText.equals("Ongoing")) {
                setCycle_booking_details2(get_admin_percent);
            } else if (defaultText.equals("History")) {
                setCycle_booking_details3(get_admin_percent);
            } else if (defaultText.equals("Cancel")) {
                setCycle_booking_details31(get_admin_percent);
            }
        }
    }

    void setCycle_booking_details1(String get_admin_percent){

        RequestQueue requestQueue= Volley.newRequestQueue(getApplicationContext());
        StringRequest stringRequest=new StringRequest(Request.Method.POST, Veriables.url + "getTableData", new Response.Listener<String>() {
            @Override
            public void onResponse(String response) {

                try {
                    JSONObject jsonObject=new JSONObject(response);
                    String get_sts=jsonObject.getString("status");
                    if (get_sts.equals("200")){
                        arrayList1=new ArrayList<>();
                        String get_msz=jsonObject.getString("message");

                        JSONArray jsonArray=new JSONArray(get_msz);
                        for (int vl = 0; vl < jsonArray.length(); vl++) {
                            JSONObject jsonObject1 = jsonArray.getJSONObject(vl);

                            String get_bookingStatus = jsonObject1.getString("bookingStatus");
                            String get_user_id = jsonObject1.getString("userId");

                            if (get_user_id.equals(userId) && (get_bookingStatus.equals("0") || get_bookingStatus.equals("1"))) {
                                String get_id = jsonObject1.getString("id");
                                String get_price = jsonObject1.getString("price");
                                String get_date = jsonObject1.getString("date");
                                String get_time = jsonObject1.getString("time");
                                String get_userName = jsonObject1.getString("userName");
                                String pickLocation = jsonObject1.getString("pickLocation");
                                String dropLocation = jsonObject1.getString("dropLocation");
                                String bookingAmount = jsonObject1.getString("bookingAmount");
                                Model_Booking_Details1 mdl=new Model_Booking_Details1();
                                if (get_bookingStatus.equals("0")){
                                    mdl.setText("Driver yet to be assigned");
                                }else {
                                    mdl.setText(get_userName);
                                }
                                mdl.setText1(get_time+", "+get_date);
                                mdl.setBooking_id(get_id);
                                mdl.setUser_name(get_userName);
                                mdl.setAdminPercent(bookingAmount);
                                mdl.setDate(get_date);
                                mdl.setTinme(get_time);
                                mdl.setPick(pickLocation);
                                mdl.setFrom(dropLocation);
                                    mdl.setText2(get_price);


                                arrayList1.add(mdl);

                            }
                            Collections.sort(arrayList1, (o1, o2) -> {
                                try {
                                    String dateTime1 = o1.getDate() + " " + o1.getTinme();
                                    String dateTime2 = o2.getDate() + " " + o2.getTinme();
                                    SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy hh:mm a", Locale.getDefault());
                                    return sdf.parse(dateTime1).compareTo(sdf.parse(dateTime2));
                                } catch (Exception e) {
                                    e.printStackTrace();
                                    return 0;
                                }
                            });
                            cycle_booking_details1.setLayoutManager(new LinearLayoutManager(getApplicationContext(),RecyclerView.VERTICAL,false));
                            Adaptor_Booking_Details1 adp=new Adaptor_Booking_Details1(arrayList1,Booking_Detaills_Png.this);
                            cycle_booking_details1.setAdapter(adp);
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
                params.put("tableName","booking");
                return params;
            }
        };requestQueue.add(stringRequest);


    }

    void setCycle_booking_details2(String get_admin_percent){


        RequestQueue requestQueue= Volley.newRequestQueue(getApplicationContext());
        StringRequest stringRequest=new StringRequest(Request.Method.POST, Veriables.url + "getTableData", new Response.Listener<String>() {
            @Override
            public void onResponse(String response) {

                try {
                    JSONObject jsonObject=new JSONObject(response);

                    String get_sts=jsonObject.getString("status");

                    if (get_sts.equals("200")){
                        arrayList2=new ArrayList<>();
                        String get_msz=jsonObject.getString("message");

                        JSONArray jsonArray=new JSONArray(get_msz);
                        for (int vl = 0; vl < jsonArray.length(); vl++) {
                            JSONObject jsonObject1 = jsonArray.getJSONObject(vl);

                            String get_bookingStatus = jsonObject1.getString("bookingStatus");
                            String get_user_id = jsonObject1.getString("userId");

                            if (get_user_id.equals(userId) && get_bookingStatus.equals("2")) {
                                String get_id = jsonObject1.getString("id");
                                String get_price = jsonObject1.getString("price");
                                String get_date = jsonObject1.getString("date");
                                String get_time = jsonObject1.getString("time");
                                String get_userName = jsonObject1.getString("userName");
                                String get_endTripOtp= jsonObject1.getString("endTripOtp");
                                Model_Booking_Details2 mdl=new Model_Booking_Details2();

                                   mdl.setText(get_userName);
                                   mdl.setText2(get_time+", "+get_date);
                                   mdl.setText3(get_endTripOtp);
                                   mdl.setDate(get_date);
                                   mdl.setTime(get_time);
                                mdl.setText4("₹ " + get_price);

                                arrayList2.add(mdl);

                            }

                            Collections.sort(arrayList2, (o1, o2) -> {
                                try {
                                    String dateTime1 = o1.getDate() + " " + o1.getTime();
                                    String dateTime2 = o2.getDate() + " " + o2.getTime();
                                    SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy hh:mm a", Locale.getDefault());
                                    return sdf.parse(dateTime1).compareTo(sdf.parse(dateTime2));
                                } catch (Exception e) {
                                    e.printStackTrace();
                                    return 0;
                                }
                            });
                            cycle_booking_details1.setLayoutManager(new LinearLayoutManager(getApplicationContext(),RecyclerView.VERTICAL,false));
                            Adaptor_Booking_Details2 adp=new Adaptor_Booking_Details2(arrayList2,getApplicationContext());
                            cycle_booking_details1.setAdapter(adp);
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
                params.put("tableName","booking");
                return params;
            }
        };requestQueue.add(stringRequest);



    }

    void setCycle_booking_details3(String get_admin_percent){



        RequestQueue requestQueue= Volley.newRequestQueue(getApplicationContext());
        StringRequest stringRequest=new StringRequest(Request.Method.POST, Veriables.url + "getTableData", new Response.Listener<String>() {
            @Override
            public void onResponse(String response) {

                try {
                    JSONObject jsonObject=new JSONObject(response);

                    String get_sts=jsonObject.getString("status");

                    if (get_sts.equals("200")){
                        arrayList3=new ArrayList<>();
                        String get_msz=jsonObject.getString("message");

                        JSONArray jsonArray=new JSONArray(get_msz);
                        for (int vl = 0; vl < jsonArray.length(); vl++) {
                            JSONObject jsonObject1 = jsonArray.getJSONObject(vl);

                            String get_bookingStatus = jsonObject1.getString("bookingStatus");
                            String get_user_id = jsonObject1.getString("userId");

                            if (get_user_id.equals(userId) && get_bookingStatus.equals("3")) {
                                String get_id = jsonObject1.getString("id");
                                String get_price = jsonObject1.getString("price");
                                String get_date = jsonObject1.getString("date");
                                String get_time = jsonObject1.getString("time");
                                String get_userName = jsonObject1.getString("userName");
                                String driverIddd= jsonObject1.getString("driverId");
                                Model_Booking_Details3 mdl=new Model_Booking_Details3();

                                mdl.setText(get_userName);
                                mdl.setText2(get_time+", "+get_date);
                                mdl.setText1("Paid Online");
                                mdl.setDriverId(driverIddd);
                                mdl.setBooking_id(get_id);
                                mdl.setValue("History");
                                mdl.setBooking_status(get_bookingStatus);



                                    mdl.setText3("₹ " + get_price);


                                arrayList3.add(mdl);

                            }
                            cycle_booking_details1.setLayoutManager(new LinearLayoutManager(getApplicationContext(),RecyclerView.VERTICAL,false));
                            Adaptor_Booking_Details_3 adp=new Adaptor_Booking_Details_3(arrayList3,Booking_Detaills_Png.this);
                            cycle_booking_details1.setAdapter(adp);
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
                params.put("tableName","booking");
                return params;
            }
        };requestQueue.add(stringRequest);

    }
    void setCycle_booking_details31(String get_admin_percent){



        RequestQueue requestQueue= Volley.newRequestQueue(getApplicationContext());
        StringRequest stringRequest=new StringRequest(Request.Method.POST, Veriables.url + "getTableData", new Response.Listener<String>() {
            @Override
            public void onResponse(String response) {

                try {
                    JSONObject jsonObject=new JSONObject(response);

                    String get_sts=jsonObject.getString("status");

                    if (get_sts.equals("200")){
                        arrayList3=new ArrayList<>();
                        String get_msz=jsonObject.getString("message");

                        JSONArray jsonArray=new JSONArray(get_msz);
                        for (int vl = 0; vl < jsonArray.length(); vl++) {
                            JSONObject jsonObject1 = jsonArray.getJSONObject(vl);

                            String get_bookingStatus = jsonObject1.getString("bookingStatus");
                            String get_user_id = jsonObject1.getString("userId");

                            if (get_user_id.equals(userId) && get_bookingStatus.equals("4")) {
                                String get_id = jsonObject1.getString("id");
                                String get_price = jsonObject1.getString("price");
                                String get_date = jsonObject1.getString("date");
                                String get_time = jsonObject1.getString("time");
                                String get_userName = jsonObject1.getString("userName");
                                String get_endTripOtp= jsonObject1.getString("endTripOtp");
                                Model_Booking_Details3 mdl=new Model_Booking_Details3();

                                mdl.setText(get_userName);
                                mdl.setText2(get_time+", "+get_date);
                                mdl.setText1("Paid Online");
                                mdl.setBooking_id(get_id);
                                mdl.setValue("Cancel");
                                mdl.setBooking_status(get_bookingStatus);



                                    mdl.setText3("₹ " + get_price);


                                arrayList3.add(mdl);

                            }
                            cycle_booking_details1.setLayoutManager(new LinearLayoutManager(getApplicationContext(),RecyclerView.VERTICAL,false));
                            Adaptor_Booking_Details_3 adp=new Adaptor_Booking_Details_3(arrayList3,Booking_Detaills_Png.this);
                            cycle_booking_details1.setAdapter(adp);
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
                params.put("tableName","booking");
                return params;
            }
        };requestQueue.add(stringRequest);

    }
}