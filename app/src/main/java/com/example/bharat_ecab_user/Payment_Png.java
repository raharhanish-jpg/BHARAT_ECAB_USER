package com.example.bharat_ecab_user;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.CheckBox;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.widget.NestedScrollView;

import com.android.volley.AuthFailureError;
import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;
import com.razorpay.Checkout;
import com.razorpay.PaymentResultListener;

import org.json.JSONException;
import org.json.JSONObject;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

public class Payment_Png extends AppCompatActivity implements PaymentResultListener {

    TextView btnPay,wallet_text,get_distance_bill,get_total_amount_bill,get_booking_amount_bill,remaining_amount_bill,get_extra_km_price,car_type_bill,passanger_bill;

    String fromLatLngString;
    String get_rate;
    String distanceText;
    String getdate;
    String formattedTime;
    String getId;
    String originalWallet;
    String originalBookingAmount;
    String get_cartyp;
    String get_random_number;
    String randomSixDigitNumber;
    String get_mobile;
    String get_name;
    String get_admin_percent;
    String km_price;
    String extraPrice;
    String userId;
    String getWallet;
    String toLatLngString;
    CheckBox checkbox_didect_wallet;
    ProgressBar payment_progress_bar;
    NestedScrollView scrol_payment;
    String get_type;
    String getprice;
    String getdriverName;
    String getdriverNumber;
    String getvehicleNumber;
    String driverId;

    private String walletDeducted = "0";
    String hike;
    String fromDistrictName;
    String toDistrictName;
    String fromStateName;
    String toStateName;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_payment_png);

        SharedPreferences sharedPreferences = getSharedPreferences("UserPrefs", Context.MODE_PRIVATE);
        userId = sharedPreferences.getString("userId", null);

         get_distance_bill = findViewById(R.id.get_distance_bill);
        payment_progress_bar = findViewById(R.id.payment_progress_bar);
        scrol_payment = findViewById(R.id.scrol_payment);
         get_total_amount_bill = findViewById(R.id.get_total_amount_bill);
         btnPay = findViewById(R.id.btnPay);
         get_booking_amount_bill = findViewById(R.id.get_booking_amount_bill);
         remaining_amount_bill = findViewById(R.id.remaining_amount_bill);
         get_extra_km_price = findViewById(R.id.get_extra_km_price);
         car_type_bill = findViewById(R.id.car_type_bill);
         passanger_bill = findViewById(R.id.passanger_bill);
        checkbox_didect_wallet = findViewById(R.id.checkbox_didect_wallet);
        wallet_text = findViewById(R.id.wallet_text);

        get_type=getIntent().getStringExtra("type");
        
        if (get_type.equals("user")){
            fromLatLngString=getIntent().getStringExtra("pickLocation");
            toLatLngString=getIntent().getStringExtra("dropLocation");
            get_rate=getIntent().getStringExtra("passenger");
            distanceText=getIntent().getStringExtra("km");
            getdate=getIntent().getStringExtra("date");
            formattedTime=getIntent().getStringExtra("time");
            get_cartyp=getIntent().getStringExtra("vehicleType");
            get_random_number=getIntent().getStringExtra("bookingId");
            randomSixDigitNumber=getIntent().getStringExtra("startTripOtp");
            get_mobile=getIntent().getStringExtra("userNumber");
            get_name=getIntent().getStringExtra("userName");
            get_admin_percent=getIntent().getStringExtra("adminPercent");
            km_price=getIntent().getStringExtra("pricePerKm");
            extraPrice=getIntent().getStringExtra("extraKmPrice");
            getWallet=getIntent().getStringExtra("wallet");
            fromDistrictName=getIntent().getStringExtra("fromName");
            toDistrictName=getIntent().getStringExtra("toName");
            fromStateName=getIntent().getStringExtra("fromStateName");
            toStateName=getIntent().getStringExtra("toStateName");
//            hike=getIntent().getStringExtra("hike");
        } else if (get_type.equals("driver")) {

            fromLatLngString=getIntent().getStringExtra("pickLocation");
            toLatLngString=getIntent().getStringExtra("dropLocation");
//            get_rate=getIntent().getStringExtra("passenger");0
            distanceText=getIntent().getStringExtra("km");
            getdate=getIntent().getStringExtra("date");
            formattedTime=getIntent().getStringExtra("time");
            get_cartyp=getIntent().getStringExtra("vehicleType");
            get_random_number=getIntent().getStringExtra("bookingId");
            randomSixDigitNumber=getIntent().getStringExtra("startTripOtp");
            get_mobile=getIntent().getStringExtra("userNumber");
            get_name=getIntent().getStringExtra("userName");
            get_admin_percent=getIntent().getStringExtra("adminPercent");
            km_price=getIntent().getStringExtra("pricePerKm");
            extraPrice=getIntent().getStringExtra("extraKmPrice");//0
            getWallet=getIntent().getStringExtra("wallet");
            getprice=getIntent().getStringExtra("price");
            getdriverName=getIntent().getStringExtra("driverName");
            getdriverNumber=getIntent().getStringExtra("driverNumber");
            getvehicleNumber=getIntent().getStringExtra("vehicleNumber");
            driverId=getIntent().getStringExtra("driverId");
            fromDistrictName=getIntent().getStringExtra("fromName");
            toDistrictName=getIntent().getStringExtra("toName");
            fromStateName=getIntent().getStringExtra("fromStateName");
            toStateName=getIntent().getStringExtra("toStateName");
            getId=getIntent().getStringExtra("id");

        }
        try {
            double total1 = Double.parseDouble(km_price); // original base price
            double percent = Double.parseDouble(get_admin_percent); // admin percent

            double bookingAmount = (total1 * percent) / 100.0; // admin fee
            double finalAmount = total1 + bookingAmount;

            get_booking_amount_bill.setText("₹" + String.format("%.0f", bookingAmount));

            btnPay.setText("Pay  ₹" + String.format("%.0f", bookingAmount));
            get_total_amount_bill.setText("₹" + String.format("%.0f", finalAmount));
        } catch (Exception e) {
            e.printStackTrace();
            Toast.makeText(getApplicationContext(), "Invalid admin % format", Toast.LENGTH_SHORT).show();
        }
        get_distance_bill.setText(distanceText);
        remaining_amount_bill.setText("₹ " + km_price);
        get_extra_km_price.setText("₹ " + extraPrice);
        wallet_text.setText("Wallet  ₹" + getWallet);
        car_type_bill.setText(get_cartyp);
        passanger_bill.setText(get_rate);
        originalWallet = getWallet;
        originalBookingAmount = get_booking_amount_bill.getText().toString().replace("₹", "").trim();

        checkbox_didect_wallet.setOnCheckedChangeListener((buttonView, isChecked) -> {
            if (isChecked) {
                try {
                    double walletBalance = Double.parseDouble(getWallet);
                    double bookingAmount = Double.parseDouble(originalBookingAmount);

                    if (walletBalance >= bookingAmount) {
                        // ✅ Case 1: wallet has enough balance
                        double remainingWallet = walletBalance - bookingAmount;
                        walletDeducted = String.valueOf((int) bookingAmount); // full amount cut from wallet

                        String updatedWallet = String.valueOf((int) remainingWallet);
                        Toast.makeText(this, "Paid from wallet. Remaining wallet: ₹" + updatedWallet, Toast.LENGTH_LONG).show();

                        btnPay.setText("Book Ride");
                        wallet_text.setText("Wallet ₹" + updatedWallet);

                        SharedPreferences sp = getSharedPreferences("UserPrefs", Context.MODE_PRIVATE);
                        sp.edit().putString("wallet", updatedWallet).apply();

                    } else {
                        // ⚠️ Case 2: wallet not enough
                        double remainingToPay = bookingAmount - walletBalance;
                        walletDeducted = String.valueOf((int) walletBalance); // only wallet balance cut

                        Toast.makeText(this, "Wallet balance insufficient. Please pay ₹" + String.format("%.0f", remainingToPay) + " extra.", Toast.LENGTH_LONG).show();

                        btnPay.setText("Pay ₹" + String.format("%.0f", remainingToPay));
                        wallet_text.setText("Wallet ₹0");

                        SharedPreferences sp = getSharedPreferences("UserPrefs", Context.MODE_PRIVATE);
                        sp.edit().putString("wallet", "0").apply();
                    }

                    Log.d("WalletDeduction", "Wallet se cut hua: " + walletDeducted);

                } catch (Exception e) {
                    e.printStackTrace();
                    Toast.makeText(this, "Error in calculation", Toast.LENGTH_SHORT).show();
                }

            } else {
                // UNDO all changes (when unchecked)
                btnPay.setText("Pay ₹" + originalBookingAmount);
                wallet_text.setText("Wallet ₹" + originalWallet);
                walletDeducted = "0"; // reset on uncheck

                SharedPreferences sp = getSharedPreferences("UserPrefs", Context.MODE_PRIVATE);
                sp.edit().putString("wallet", originalWallet).apply();
            }
        });

        btnPay.setOnClickListener(v -> {
            String amountStr = btnPay.getText().toString().replace("Pay", "").replace("₹", "").trim();
            double amount = 0;
            try {
                amount = Double.parseDouble(amountStr);
            } catch (Exception ignored) {}

            if (amount <= 0) {

                if (get_type.equals("user")){
                    pay();
                } else if (get_type.equals("driver")) {

                    pay1();

                }
            } else {
                RazorpayApi(String.valueOf(amount));
            }
        });
    }
    private void RazorpayApi(String amount) {
        RequestQueue queue = Volley.newRequestQueue(getApplicationContext());
        StringRequest request = new StringRequest(Request.Method.POST, Veriables.url + "razorpayOrderId", new Response.Listener<String>() {
            @Override
            public void onResponse(String response) {

                try {
                    JSONObject jsonObject = new JSONObject(response);

                    Log.d("vxgxxzzdsfs",response);

                    String id = jsonObject.getString("id");
                    String amount = jsonObject.getString("amount");

                        startPay(id,amount);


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
                Map<String,String> params = new HashMap<>();
                params.put("amout",amount);
                params.put("apiKey","rzp_test_R8nygeSybdM4wf");
                params.put("secret","tD7Bk36KO1mTipnywS7gpDWA");
                return params;
            }
        };

        queue.add(request);
    }

    private void startPay(String id, String amount) {

        Checkout checkout = new Checkout();
        checkout.setKeyID("rzp_test_R8nygeSybdM4wf");

        try {

            JSONObject jsonObject = new JSONObject();
            jsonObject.put("id",id);
            jsonObject.put("currency","INR");
            jsonObject.put("amount",amount);

            checkout.open(Payment_Png.this,jsonObject);

        }catch (Exception e){
            e.printStackTrace();
        }

    }

    @Override
    public void onPaymentSuccess(String s) {
        if (get_type.equals("user")){
            pay();
        } else if (get_type.equals("driver")) {

            pay1();

        }
    }

    @Override
    public void onPaymentError(int i, String s) {

        Toast.makeText(this, "Payment Failed", Toast.LENGTH_SHORT).show();

    }

    void  pay(){

        scrol_payment.setVisibility(View.GONE);
        btnPay.setVisibility(View.GONE);
        payment_progress_bar.setVisibility(View.VISIBLE);
        SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy, hh:mm a", Locale.getDefault());
        String currentDateTime = sdf.format(new Date());
        RequestQueue requestQueue1= Volley.newRequestQueue(getApplicationContext());
        StringRequest stringRequest1=new StringRequest(com.android.volley.Request.Method.POST, Veriables.url + "insertUpdate", new com.android.volley.Response.Listener<String>() {
            @Override
            public void onResponse(String response) {
                try {
                    JSONObject jsonObject2=new JSONObject(response);

                    Log.d("jgcutdjcjdctucggc",response);

                    String get_sts=jsonObject2.getString("status");
                    if (get_sts.equals("200")){
                            if (!walletDeducted.equals("0")) {
                                RequestQueue requestQueue3=Volley.newRequestQueue(getApplicationContext());
                                StringRequest stringRequest3=new StringRequest(Request.Method.POST, Veriables.url + "updateWallet", new Response.Listener<String>() {
                                    @Override
                                    public void onResponse(String s) {

                                        Log.d("khjcutdugcvjgu",s);

                                        try {
                                            JSONObject jsonObject3=new JSONObject(s);

                                            String get_s=jsonObject3.getString("status");
                                            if (get_s.equals("200")){
                                                Toast.makeText(Payment_Png.this, "Booking added successfully", Toast.LENGTH_SHORT).show();
                                                startActivity(new Intent(getApplicationContext(), Home_Png.class));
                                                finishAffinity();
                                            }

                                        } catch (JSONException e) {
                                            e.printStackTrace();
                                        }

                                    }
                                }, new Response.ErrorListener() {
                                    @Override
                                    public void onErrorResponse(VolleyError volleyError) {

                                    }
                                }){
                                    @Nullable
                                    @Override
                                    protected Map<String, String> getParams() {
                                        Map<String,String> params=new HashMap<>();
                                        params.put("userId",userId);
                                        params.put("bookingId",get_random_number);
                                        params.put("amount",walletDeducted);
                                        return params;
                                    }
                                };requestQueue3.add(stringRequest3);
                            }else {
                                Toast.makeText(Payment_Png.this, "Booking added successfully", Toast.LENGTH_SHORT).show();
                                startActivity(new Intent(getApplicationContext(), Home_Png.class));
                                finishAffinity();
                            }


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
                params.put("pickLocation",fromLatLngString);
                params.put("dropLocation",toLatLngString);
                params.put("passenger",get_rate);
                params.put("km",distanceText);
                params.put("date",getdate);
                params.put("time",formattedTime);
                params.put("userId",userId);
                params.put("vehicleType",get_cartyp);
                params.put("bookingId",get_random_number);
                params.put("tableName","booking");
                params.put("bookingStatus","0");
                params.put("startTripOtp",randomSixDigitNumber);
                params.put("price",km_price);
                params.put("act","add");
                params.put("userNumber",get_mobile);
                params.put("userName",get_name);
                params.put("adminPercent",get_admin_percent);
                params.put("bookingAmount",originalBookingAmount);
                params.put("pricePerKm",km_price);
                params.put("extraKmPrice",extraPrice);
                String fromAddress = "";
                String toAddress = "";

                String safeFromDistrict = fromDistrictName != null ? fromDistrictName.trim() : "";
                String safeFromState = fromStateName != null ? fromStateName.trim() : "";
                String safeToDistrict = toDistrictName != null ? toDistrictName.trim() : "";
                String safeToState = toStateName != null ? toStateName.trim() : "";


                fromAddress = safeFromDistrict + ", " + safeFromState;
                toAddress = safeToDistrict + ", " + safeToState;


                params.put("fromAddress", fromAddress);
                params.put("toAddress", toAddress);

                params.put("createdAt",currentDateTime);
                return params;
            }
        };requestQueue1.add(stringRequest1);

    }
    void  pay1(){
        btnPay.setVisibility(View.GONE);
        payment_progress_bar.setVisibility(View.VISIBLE);
        SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy, hh:mm a", Locale.getDefault());
        String currentDateTime = sdf.format(new Date());

        RequestQueue requestQueue= Volley.newRequestQueue(getApplicationContext());
        StringRequest stringRequest=new StringRequest(com.android.volley.Request.Method.POST, Veriables.url + "insertUpdate", new com.android.volley.Response.Listener<String>() {
            @Override
            public void onResponse(String response) {
                try {
                    JSONObject jsonObject2=new JSONObject(response);

                    Log.d("get_status_apieshaha",response);
                    String get_sts=jsonObject2.getString("status");
                    if (get_sts.equals("200")){


                        scrol_payment.setVisibility(View.GONE);

        RequestQueue requestQueue1= Volley.newRequestQueue(getApplicationContext());
        StringRequest stringRequest1=new StringRequest(com.android.volley.Request.Method.POST, Veriables.url + "insertUpdate", new com.android.volley.Response.Listener<String>() {
            @Override
            public void onResponse(String response) {
                try {
                    JSONObject jsonObject2=new JSONObject(response);

                    Log.d("jgcutdjcjdctucggc",response);

                    String get_sts=jsonObject2.getString("status");
                    if (get_sts.equals("200")){

//                        Toast.makeText(Payment_Png.this, "Booking added successfully", Toast.LENGTH_SHORT).show();
//                        startActivity(new Intent(getApplicationContext(), Home_Png.class));
//                        finishAffinity();

                       if (!walletDeducted.equals("0")) {
                                RequestQueue requestQueue3=Volley.newRequestQueue(getApplicationContext());
                                StringRequest stringRequest3=new StringRequest(Request.Method.POST, Veriables.url + "updateWallet", new Response.Listener<String>() {
                                    @Override
                                    public void onResponse(String s) {

                                        try {
                                            JSONObject jsonObject3=new JSONObject(s);

                                            Log.d("mbcggcjcujc",s);

                                            String get_s=jsonObject3.getString("status");
                                            if (get_s.equals("200")){
                                                Toast.makeText(Payment_Png.this, "Booking added successfully", Toast.LENGTH_SHORT).show();
                                                startActivity(new Intent(getApplicationContext(), Home_Png.class));
                                                finishAffinity();
                                            }

                                        } catch (JSONException e) {
                                            e.printStackTrace();
                                        }

                                    }
                                }, new Response.ErrorListener() {
                                    @Override
                                    public void onErrorResponse(VolleyError volleyError) {

                                    }
                                }){
                                    @Nullable
                                    @Override
                                    protected Map<String, String> getParams() {
                                        Map<String,String> params=new HashMap<>();
                                        params.put("userId",userId);
                                        params.put("bookingId",get_random_number);
                                        params.put("amount",walletDeducted);
                                        return params;
                                    }
                                };requestQueue3.add(stringRequest3);
                            }else {
                                Toast.makeText(Payment_Png.this, "Booking added successfully", Toast.LENGTH_SHORT).show();
                                startActivity(new Intent(getApplicationContext(), Home_Png.class));
                                finishAffinity();
                            }
                    }else {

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
//                params.put("pickLocation",fromLatLngString);
//                params.put("dropLocation",toLatLngString);
//                params.put("passenger",get_rate);
//                params.put("km",distanceText);
//                params.put("date",getdate);
//                params.put("time",formattedTime);
//                params.put("userId",userId);
//                params.put("vehicleType",get_cartyp);
//                params.put("bookingId",get_random_number);
//                params.put("tableName","booking");
//                params.put("bookingStatus","0");
//                params.put("startTripOtp",randomSixDigitNumber);
//                params.put("price",km_price);
//                params.put("act","add");
//                params.put("userNumber",get_mobile);
//                params.put("userName",get_name);
//                params.put("adminPercent",get_admin_percent);
//                params.put("pricePerKm",km_price);
//                params.put("extraKmPrice",extraPrice);
//                params.put("createdAt",currentDateTime);


                params.put("pickLocation",fromLatLngString);
                params.put("dropLocation",toLatLngString);
                params.put("km",distanceText);
                params.put("date",getdate);
                params.put("time",formattedTime);
                params.put("vehicleNumber",getvehicleNumber);
                params.put("userId",userId);
                params.put("vehicleType",get_cartyp);
                params.put("bookingId",get_random_number);
                params.put("tableName","booking");
                params.put("bookingStatus","1");
                params.put("startTripOtp",randomSixDigitNumber);
                params.put("bookingAmount",originalBookingAmount);
                params.put("price",km_price);
                params.put("driverId",driverId);
                params.put("act","add");
                params.put("userNumber",get_mobile);
                params.put("adminPercent",get_admin_percent);
                params.put("pricePerKm",km_price);
                params.put("userName",get_name);
                params.put("driverName",getdriverName);
                params.put("driverNumber",getdriverNumber);
                params.put("extraKmPrice",extraPrice);
                String fromAddress = "";
                String toAddress = "";


                String safeFromDistrict = fromDistrictName != null ? fromDistrictName.trim() : "";
                String safeFromState = fromStateName != null ? fromStateName.trim() : "";
                String safeToDistrict = toDistrictName != null ? toDistrictName.trim() : "";
                String safeToState = toStateName != null ? toStateName.trim() : "";


                fromAddress = safeFromDistrict + ", " + safeFromState;
                toAddress = safeToDistrict + ", " + safeToState;

                params.put("fromAddress", fromAddress);
                params.put("toAddress", toAddress);

                params.put("createdAt",currentDateTime);

                return params;
            }
        };requestQueue1.add(stringRequest1);

                    }else {
//                        add_cab_details_progress_bar.setVisibility(View.GONE);
//                        scl_add_cab_details.setVisibility(View.VISIBLE);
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
                params.put("tableName","driverRoute");
                params.put("status","1");
                params.put("id",getId);
                params.put("act","edit");
                return params;
            }
        };requestQueue.add(stringRequest);

    }
}