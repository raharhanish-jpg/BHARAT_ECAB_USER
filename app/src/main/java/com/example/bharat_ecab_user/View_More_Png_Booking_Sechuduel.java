package com.example.bharat_ecab_user;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import android.annotation.SuppressLint;
import android.location.Address;
import android.location.Geocoder;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
public class View_More_Png_Booking_Sechuduel extends AppCompatActivity {
    String get_booking_id;
    String get_val;
    ImageView back_press;
    String get_admin_percent;
    String per_km_price;
    LinearLayout ln_cancel,linear_cancel_detauls;
    TextView get_total_cancel_layout_details,get_time_cancel_layout_details,get_gst_cancel_layout_details,get_amt_cancel_layout_details,text_time_date1,otp_get_details,get_driver_number_details,get_driver_name_details,base_km_details,total_km_details,payment_balance_details,text_pick_location_details,text_drop_location_details,get_cab_number_details,car_type_details,price_details;
    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_view_more_png_booking_sechuduel);
        back_press=findViewById(R.id.back_press);
        ln_cancel=findViewById(R.id.ln_cancel);
        linear_cancel_detauls=findViewById(R.id.linear_cancel_detauls);
        text_pick_location_details=findViewById(R.id.text_pick_location_details);
        text_drop_location_details=findViewById(R.id.text_drop_location_details);
        get_amt_cancel_layout_details=findViewById(R.id.get_amt_cancel_layout_details);
        get_gst_cancel_layout_details=findViewById(R.id.get_gst_cancel_layout_details);
        get_total_cancel_layout_details=findViewById(R.id.get_total_cancel_layout_details);
        get_time_cancel_layout_details=findViewById(R.id.get_time_cancel_layout_details);
        text_time_date1=findViewById(R.id.text_time_date1);
        base_km_details=findViewById(R.id.base_km_details);
        get_driver_name_details=findViewById(R.id.get_driver_name_details);
        get_driver_number_details=findViewById(R.id.get_driver_number_details);
        otp_get_details=findViewById(R.id.otp_get_details);
        car_type_details=findViewById(R.id.car_type_details);
        total_km_details=findViewById(R.id.total_km_details);
        price_details=findViewById(R.id.price_details);
        get_cab_number_details=findViewById(R.id.get_cab_number_details);
        payment_balance_details=findViewById(R.id.payment_balance_details);
        get_booking_id=getIntent().getStringExtra("booking_id");
        get_val=getIntent().getStringExtra("value");
        if (get_val != null) {
            if (get_val.equals("schedule")) {
                otp_get_details.setVisibility(View.VISIBLE);
                linear_cancel_detauls.setVisibility(View.GONE);
                ln_cancel.setVisibility(View.VISIBLE);
            } else if (get_val.equals("history")) {
                otp_get_details.setVisibility(View.GONE);
                linear_cancel_detauls.setVisibility(View.GONE);
                ln_cancel.setVisibility(View.VISIBLE);
            }else if (get_val.equals("Cancel")){
                otp_get_details.setVisibility(View.GONE);
                ln_cancel.setVisibility(View.GONE);
                linear_cancel_detauls.setVisibility(View.VISIBLE);
            }
        }else {

        }

        back_press.setOnClickListener(v->onBackPressed());
                        RequestQueue requestQueue1= Volley.newRequestQueue(getApplicationContext());
                        StringRequest stringRequest1=new StringRequest(Request.Method.POST, Veriables.url + "getTableData", new Response.Listener<String>() {
                            @Override
                            public void onResponse(String response) {
                                try {
                                    JSONObject jsonObject=new JSONObject(response);
                                    Log.d("kjbb2jfb",response);
                                    String get_sts=jsonObject.getString("status");
                                    if (get_sts.equals("200")){
                                        String get_msz=jsonObject.getString("message");
                                        JSONArray jsonArray=new JSONArray(get_msz);
                                        for (int vl=0;jsonArray.length()>vl;vl++){
                                            JSONObject jsonObject1=jsonArray.getJSONObject(vl);
                                            String get_vechicleNumber1=jsonObject1.getString("vehicleNumber");
                                            String fuelType=jsonObject1.getString("fuelType");
                                            String getpickLocation=jsonObject1.getString("pickLocation");
                                            String getdropLocation=jsonObject1.getString("dropLocation");
                                            String getkm=jsonObject1.getString("km");
                                            String getprice=jsonObject1.getString("price");
                                            String getdate=jsonObject1.getString("date");
                                            String gettime=jsonObject1.getString("time");
                                            String getvehicleType=jsonObject1.getString("vehicleType");
                                            String getluggageCarrier=jsonObject1.getString("luggageCarrier");
                                            String getpassenger=jsonObject1.getString("passenger");
                                            String getstartTripOtp=jsonObject1.getString("startTripOtp");
                                            String getuserName=jsonObject1.getString("driverName");
                                            String getuserNumber=jsonObject1.getString("driverNumber");
                                            String timeLeft=jsonObject1.getString("timeLeft");
                                            String totalRefund=jsonObject1.getString("totalRefund");
                                            String gstCharge=jsonObject1.getString("gstCharge");
                                            String refundAmount=jsonObject1.getString("refundAmount");
                                            text_time_date1.setText(getdate+",  "+gettime);
                                            car_type_details.setText("Car Type:  "+getvehicleType);
                                            price_details.setText("₹ "+getprice);
                                            get_cab_number_details.setText("Vehicle Number:  "+get_vechicleNumber1);
                                            base_km_details.setText(getkm);
                                            get_time_cancel_layout_details.setText(timeLeft);
                                            get_total_cancel_layout_details.setText(totalRefund);
                                            get_gst_cancel_layout_details.setText(gstCharge);
                                            get_amt_cancel_layout_details.setText(refundAmount);
                                            get_driver_name_details.setText("Driver Name:  "+getuserName);
                                            get_driver_number_details.setText("Driver Number:  "+getuserNumber);
                                            total_km_details.setText(getkm);
                                            payment_balance_details.setText("₹ " + getprice);
                                            try {
                                                SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy hh:mm a", Locale.getDefault());
                                                Date bookingDateTime = sdf.parse(getdate + " " + gettime);
                                                Date currentTime = new Date();
                                                Calendar cal = Calendar.getInstance();
                                                cal.setTime(currentTime);
                                                cal.add(Calendar.HOUR_OF_DAY, 2);
                                                Date currentPlusTwo = cal.getTime();
                                                if (currentPlusTwo.compareTo(bookingDateTime) >= 0) {
                                                    otp_get_details.setText("Your OTP:  "+getstartTripOtp);
                                                } else {
                                                    otp_get_details.setText("Your OTP will seen before 2 hours of your booking time");
                                                }
                                            } catch (Exception e) {
                                                e.printStackTrace();
                                                otp_get_details.setText("Error");
                                            }
                                            String[] pickLatLng = getpickLocation.split(",");
                                            double pickLat = Double.parseDouble(pickLatLng[0]);
                                            double pickLng = Double.parseDouble(pickLatLng[1]);
                                            String[] dropLatLng = getdropLocation.split(",");
                                            double dropLat = Double.parseDouble(dropLatLng[0]);
                                            double dropLng = Double.parseDouble(dropLatLng[1]);
                                            Geocoder geocoder = new Geocoder(getApplicationContext(), Locale.getDefault());
                                            try {
                                                // Get pick address
                                                List<Address> pickAddresses = geocoder.getFromLocation(pickLat, pickLng, 1);
                                                String pickAddress = "";
                                                if (pickAddresses != null && !pickAddresses.isEmpty()) {
                                                    pickAddress = pickAddresses.get(0).getAddressLine(0);
                                                }
                                                List<Address> dropAddresses = geocoder.getFromLocation(dropLat, dropLng, 1);
                                                String dropAddress = "";
                                                if (dropAddresses != null && !dropAddresses.isEmpty()) {
                                                    dropAddress = dropAddresses.get(0).getAddressLine(0);
                                                }
                                                text_pick_location_details.setText(pickAddress);
                                                text_drop_location_details.setText(dropAddress);
                                                text_pick_location_details.setSelected(true);
                                                text_drop_location_details.setSelected(true);
                                            } catch (IOException e) {
                                                e.printStackTrace();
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
                                params.put("tableName","booking");
                                params.put("id",get_booking_id);
                                return params;
                            }
                        };requestQueue1.add(stringRequest1);



    }
}