package com.example.bharat_ecab_user;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;

import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;
import com.example.bharat_ecab_user.Adaptor.Adaptor_Booking_Details_3;
import com.example.bharat_ecab_user.Model.Model_Booking_Details3;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;


public class HistoryFragment extends Fragment {

    String userId;

    ArrayList<Model_Booking_Details3> arrayList3;

    RecyclerView cycle_booking_details1;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View view= inflater.inflate(R.layout.fragment_history, container, false);

        cycle_booking_details1=view.findViewById(R.id.cycle_history);
        SharedPreferences sharedPreferences = getActivity().getSharedPreferences("UserPrefs", Context.MODE_PRIVATE);
        userId = sharedPreferences.getString("userId",null);

        setCycle_booking_details3();

        return view;
    }

    void setCycle_booking_details3(){

        RequestQueue requestQueue = Volley.newRequestQueue(getContext());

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
                            String get_user_id = jsonObject1.getString("useId");

                            if (get_user_id.equals(userId) && get_bookingStatus.equals("3")) {
                                String get_id = jsonObject1.getString("id");
                                String get_price = jsonObject1.getString("price");
                                String get_date = jsonObject1.getString("date");
                                String get_time = jsonObject1.getString("time");
                                String get_userName = jsonObject1.getString("userName");
                                String get_endTripOtp= jsonObject1.getString("endTripOtp");
                                String adminPercent= jsonObject1.getString("adminPercent");
                                Model_Booking_Details3 mdl=new Model_Booking_Details3();

                                mdl.setText(get_userName);
                                mdl.setText2(get_time+", "+get_date);
                                mdl.setText1("Paid Online");
                                mdl.setBooking_id(get_id);
                                mdl.setBooking_status(get_bookingStatus);


                                try {
                                    double price = Double.parseDouble(get_price);
                                    double percent = Double.parseDouble(adminPercent);
                                    double reducedPrice = price - (price * (percent / 100.0));
                                    String finalPrice = String.format("%.2f", reducedPrice);
                                    mdl.setText3("₹ " + finalPrice);
                                } catch (NumberFormatException e) {
                                    mdl.setText3("₹ 0.00");
                                    e.printStackTrace();
                                }

                                arrayList3.add(mdl);

                            }
                            cycle_booking_details1.setLayoutManager(new LinearLayoutManager(getContext(), RecyclerView.VERTICAL,false));
                            Adaptor_Booking_Details_3 adp=new Adaptor_Booking_Details_3(arrayList3, (Activity) getContext());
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