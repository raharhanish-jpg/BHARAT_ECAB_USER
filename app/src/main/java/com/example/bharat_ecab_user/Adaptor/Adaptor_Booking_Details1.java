package com.example.bharat_ecab_user.Adaptor;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.location.Address;
import android.location.Geocoder;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;
import com.example.bharat_ecab_user.Booking_Detaills_Png;
import com.example.bharat_ecab_user.Model.Model_Booking_Details1;
import com.example.bharat_ecab_user.R;
import com.example.bharat_ecab_user.Veriables;
import com.example.bharat_ecab_user.View_More_Png_Booking_Sechuduel;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

public class Adaptor_Booking_Details1 extends RecyclerView.Adapter<Adaptor_Booking_Details1.holder> {

    ArrayList<Model_Booking_Details1> arrayList;

    Activity context;

    public Adaptor_Booking_Details1(ArrayList<Model_Booking_Details1> arrayList, Activity context) {
        this.arrayList = arrayList;
        this.context = context;

    }

    @NonNull
    @Override
    public Adaptor_Booking_Details1.holder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        View view = LayoutInflater.from(context).inflate(R.layout.layou_booking_details1,parent,false);

        return new holder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull Adaptor_Booking_Details1.holder holder, @SuppressLint("RecyclerView") int position) {

        holder.text.setText(arrayList.get(position).getText());
        holder.text1.setText(arrayList.get(position).getText1());
        holder.text2.setText("₹ " +arrayList.get(position).getText2());

        String pickLatLngStr = arrayList.get(position).getPick(); // pickup lat,lng
        String dropLatLngStr = arrayList.get(position).getFrom(); // drop lat,lng

        String pickArea = "Unknown";
        String dropArea = "Unknown";


        Geocoder geocoder = new Geocoder(holder.itemView.getContext(), Locale.getDefault());

        if (pickLatLngStr != null && pickLatLngStr.contains(",")) {
            String[] pickLatLngParts = pickLatLngStr.split(",");
            double pickLat = Double.parseDouble(pickLatLngParts[0]);
            double pickLng = Double.parseDouble(pickLatLngParts[1]);

            try {
                List<Address> pickAddresses = geocoder.getFromLocation(pickLat, pickLng, 1);
                if (pickAddresses != null && !pickAddresses.isEmpty()) {
                    Address pickAddress = pickAddresses.get(0);
                    pickArea = "";

                    if (pickAddress.getSubLocality() != null)
                        pickArea += pickAddress.getSubLocality();
                    if (pickAddress.getLocality() != null)
                        pickArea += (pickArea.isEmpty() ? "" : ", ") + pickAddress.getLocality();
                    if (pickAddress.getAdminArea() != null)
                        pickArea += (pickArea.isEmpty() ? "" : ", ") + pickAddress.getAdminArea();
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
        }

        if (dropLatLngStr != null && dropLatLngStr.contains(",")) {
            String[] dropLatLngParts = dropLatLngStr.split(",");
            double dropLat = Double.parseDouble(dropLatLngParts[0]);
            double dropLng = Double.parseDouble(dropLatLngParts[1]);

            try {
                List<Address> dropAddresses = geocoder.getFromLocation(dropLat, dropLng, 1);
                if (dropAddresses != null && !dropAddresses.isEmpty()) {
                    Address dropAddress = dropAddresses.get(0);
                    dropArea = "";

                    if (dropAddress.getSubLocality() != null)
                        dropArea += dropAddress.getSubLocality();
                    if (dropAddress.getLocality() != null)
                        dropArea += (dropArea.isEmpty() ? "" : ", ") + dropAddress.getLocality();
                    if (dropAddress.getAdminArea() != null)
                        dropArea += (dropArea.isEmpty() ? "" : ", ") + dropAddress.getAdminArea();
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
        }

// ✅ Final result: "Rohini, Delhi to CP, Delhi"
        String finalLocation = pickArea + "--- To ---" + dropArea;
        holder.pick_from_drop_to.setText(finalLocation);


        if (arrayList.get(position).getText().equals("Driver yet to be assigned")){
            holder.relative_layout_booking_details1.setAlpha(0.3f);
        }else {
            holder.relative_layout_booking_details1.setAlpha(1f);
            holder.itemView.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    String bookingDate = arrayList.get(position).getDate();   // format: "dd-MM-yyyy"
                    String bookingTime = arrayList.get(position).getTinme(); // format: "hh:mm a" (e.g. "03:06 PM")

                    String dateTimeString = bookingDate + " " + bookingTime;

                    try {

                        SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy hh:mm a", Locale.getDefault());
                        Date bookingDateTime = sdf.parse(dateTimeString);

                        // Step 2: Get current time
                        Date currentTime = new Date();

                        // Step 3: Check if booking time has already passed
                        if (currentTime.compareTo(bookingDateTime) >= 0) {
                            // Booking time has passed, allow details page
                            Intent intent = new Intent(context, View_More_Png_Booking_Sechuduel.class);
                            intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                            intent.putExtra("booking_id", arrayList.get(position).getBooking_id());
                            intent.putExtra("value", "schedule");
                            context.startActivity(intent);
                        } else {
                            Calendar cal = Calendar.getInstance();
                            cal.setTime(currentTime);
                            cal.add(Calendar.HOUR_OF_DAY, 1);
                            Date currentPlusTwoHours = cal.getTime();

                            // Step 5: Check if current time + 2 hours is after booking time
                            if (currentPlusTwoHours.compareTo(bookingDateTime) >= 0) {
                                // Less than or equal to 2 hours left, allow details page
                                Intent intent = new Intent(context, View_More_Png_Booking_Sechuduel.class);
                                intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                                intent.putExtra("booking_id", arrayList.get(position).getBooking_id());
                                context.startActivity(intent);
                            } else {
                                // More than 2 hours left, show toast
                                Toast.makeText(context, "You can see details before 1 hours left of booking", Toast.LENGTH_SHORT).show();
                            }
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                        Toast.makeText(context, "Error parsing date/time", Toast.LENGTH_SHORT).show();
                    }
                }
            });
        }

        holder.view_details.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy, hh:mm a", Locale.getDefault());
                String currentDateTime = sdf.format(new Date());

                LayoutInflater inflater = LayoutInflater.from(context);
                View view = inflater.inflate(R.layout.dialog_user_problem, null);
                AlertDialog dialog = new AlertDialog.Builder(context).setView(view).create();
                dialog.show();
                @SuppressLint("MissingInflatedId")

                // Define views
                TextView txtRefundAmt = view.findViewById(R.id.get_amt_cancel_layout);
                TextView txtTimeLeft = view.findViewById(R.id.get_time_cancel_layout);
                TextView txtGSTAmt = view.findViewById(R.id.get_gst_cancel_layout);
                TextView txtTotalRefund = view.findViewById(R.id.get_total_cancel_layout);
                TextView btnSubmit = view.findViewById(R.id.submit_problem_btn);
                LinearLayout gstLayout = view.findViewById(R.id.ln_cancel_layout);
                LinearLayout ln_totl = view.findViewById(R.id.ln_totl);

                // Get data from the booking details
                String getTime = arrayList.get(position).getTinme();
                String getDate = arrayList.get(position).getDate();

                // Fetch admin percent and cancellation values
                RequestQueue requestQueue11 = Volley.newRequestQueue(context);
                StringRequest stringRequest11 = new StringRequest(Request.Method.POST, Veriables.url + "getTableData",
                        response1 -> {
                            try {
                                JSONObject jsonObject1 = new JSONObject(response1);
                                if (jsonObject1.getString("status").equals("200")) {
                                    String get_msz = jsonObject1.getString("message");
                                    String userAdminAmount = "0"; // Initialize
                                    String userCancelPercent = "0"; // Initialize
                                    JSONArray jsonArray = new JSONArray(get_msz);
                                    for (int vl = 0; vl < jsonArray.length(); vl++) {
                                        JSONObject jsonObject12 = jsonArray.getJSONObject(vl);
                                        userCancelPercent = jsonObject12.getString("userCancelPercent");
                                        userAdminAmount = jsonObject12.getString("userAdminAmount");
                                    }

                                    // Calculate refund, gst and total amount
                                    double adminAmount = Double.parseDouble(arrayList.get(position).getAdminPercent()); // Refund Amount
                                    double cancelPercent = Double.parseDouble(userCancelPercent);
                                    double userAdminAmountValue = Double.parseDouble(userAdminAmount);

                                    // GST Amount Calculation: (Admin Amount - User Cancel Percent%) + User Admin Amount
                                    double gstAmount = (adminAmount - (adminAmount * (cancelPercent / 100))) + userAdminAmountValue;
                                    // Total Refund = Refund Amount - GST Amount
                                    double totalRefund = adminAmount - gstAmount;

                                    // Setting the values
                                    txtGSTAmt.setText("₹ " + String.format(Locale.getDefault(), "%.2f", gstAmount)); // Set GST Amount
                                    txtTotalRefund.setText("₹ " + String.format(Locale.getDefault(), "%.2f", totalRefund)); // Set Total Refund

                                    // If GST is 0, hide the GST layout
                                    if (gstAmount == 0) {
                                        gstLayout.setVisibility(View.GONE);
                                        ln_totl.setVisibility(View.GONE);
                                    }
                                }
                            } catch (JSONException e) {
                                e.printStackTrace();
                            }
                        }, error -> {
                    // Handle error
                }) {
                    @Override
                    protected Map<String, String> getParams() {
                        Map<String, String> params = new HashMap<>();
                        params.put("tableName", "admin");
                        return params;
                    }
                };
                requestQueue11.add(stringRequest11);

                // Calculate time left and refund based on booking time
                try {
                    SimpleDateFormat sdf1 = new SimpleDateFormat("dd-MM-yyyy hh:mm a", Locale.getDefault());
                    Date bookingDateTime = sdf1.parse(getDate + " " + getTime);
                    Date currentDateTime1 = new Date();

                    long diffMillis = bookingDateTime.getTime() - currentDateTime1.getTime();
                    long diffMinutes = diffMillis / (60 * 1000);

                    if (diffMillis <= 0) {
                        txtTimeLeft.setText("Booking Expired");
                        txtTimeLeft.setTextColor(Color.RED);

                        txtRefundAmt.setText("₹ 0");
                        txtGSTAmt.setText("₹ 0");
                        txtTotalRefund.setText("₹ 0");

                        gstLayout.setVisibility(View.GONE);
                        ln_totl.setVisibility(View.GONE);

                    } else {
                        long hours = diffMinutes / 60;
                        long minutes = diffMinutes % 60;

                        txtTimeLeft.setText(hours + "h " + minutes + "m left");
                        txtTimeLeft.setTextColor(Color.parseColor("#008000"));

                        if (diffMinutes >= 60) {
                            // Show refund amount if more than 1 hour left
                            txtRefundAmt.setText("₹ " + arrayList.get(position).getAdminPercent());
                        } else {
                            txtRefundAmt.setText("₹ 0");
                            txtTotalRefund.setText("₹ 0");
                            gstLayout.setVisibility(View.GONE); // Hide cancel layout if < 1 hour
                            ln_totl.setVisibility(View.GONE); // Hide cancel layout if < 1 hour
                        }
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                    txtTimeLeft.setText("Error");
                    txtRefundAmt.setText("₹ 0");
                    txtGSTAmt.setText("₹ 0");
                    txtTotalRefund.setText("₹ 0");
                }

                btnSubmit.setOnClickListener(view1 -> {
                    RequestQueue requestQueue1 = Volley.newRequestQueue(context);
                    StringRequest stringRequest1 = new StringRequest(Request.Method.POST, Veriables.url + "userCancelFinal",
                            response1 -> {
                                try {
                                    JSONObject jsonObject1 = new JSONObject(response1);
                                    if (jsonObject1.getString("status").equals("200")) {

                                        RequestQueue requestQueue = Volley.newRequestQueue(context);
                                        StringRequest stringRequest = new StringRequest(Request.Method.POST, Veriables.url + "insertUpdate",
                                                response -> {
                                                    try {
                                                        JSONObject jsonObject = new JSONObject(response);
                                                        if (jsonObject.getString("status").equals("200")) {
                                                            Toast.makeText(context, "Booking cancelled!", Toast.LENGTH_SHORT).show();
                                                            dialog.dismiss();
                                                            arrayList.remove(position);
                                                            notifyItemRemoved(position);
                                                            notifyItemRangeChanged(position, arrayList.size());
                                                        }
                                                    } catch (JSONException e) {
                                                        e.printStackTrace();
                                                    }
                                                }, error -> {
                                            // Handle error
                                        }) {
                                            @Override
                                            protected Map<String, String> getParams() {
                                                Map<String, String> params = new HashMap<>();
                                                params.put("tableName", "booking");
                                                params.put("id", arrayList.get(position).getBooking_id());
                                                params.put("bookingStatus", "4");
                                                params.put("bookingCancelTime", currentDateTime);
                                                params.put("act", "edit");
                                                String refundVal = txtRefundAmt.getText().toString();
                                                String gstVal = txtGSTAmt.getText().toString();
                                                String totalVal = txtTotalRefund.getText().toString();
                                                String timeVal = txtTimeLeft.getText().toString(); // direct text (ex: "2h 10m left")

                                                // agar less than 1 hour ki condition thi to already 0 set hua hai upar
                                                // so directly bhej denge

                                                if(refundVal.equals("0")) {
                                                    params.put("refundAmount","₹0");
                                                    params.put("gstCharge","₹0");
                                                    params.put("totalRefund","₹0");

                                                } else {
                                                    params.put("refundAmount", refundVal);
                                                    params.put("gstCharge", gstVal);
                                                    params.put("totalRefund", totalVal);

                                                }
                                                params.put("timeLeft", timeVal);

                                                return params;
                                            }
                                        };
                                        requestQueue.add(stringRequest);
                                    }
                                } catch (JSONException e) {
                                    e.printStackTrace();
                                }
                            }, error -> {
                        // Handle error
                    }) {
                        @Override
                        protected Map<String, String> getParams() {
                            Map<String, String> params = new HashMap<>();
                            params.put("id", arrayList.get(position).getBooking_id());
                            return params;
                        }
                    };

                    requestQueue1.add(stringRequest1);
                });
            }
        });




//        holder.view_details.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v) {
//                SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy, hh:mm a", Locale.getDefault());
//                String currentDateTime = sdf.format(new Date());
//                android.app.AlertDialog dialog = new AlertDialog.Builder(context)
//                        .setTitle("Cancel Booking?")
//                        .setMessage("Do you want to cancel?")
//                        .setPositiveButton("Yes", (dialogInterface, which) -> {
//
//
//                            RequestQueue requestQueue1 = Volley.newRequestQueue(context);
//                            StringRequest stringRequest1 = new StringRequest(Request.Method.POST, Veriables.url + "userCancelFinal",
//                                    response1 -> {
//
//                                        Log.d("wheecvwie",response1);
//
//                                        try {
//                                            JSONObject jsonObject1 = new JSONObject(response1);
//                                            String get_sts1 = jsonObject1.getString("status");
//
//                                            if (get_sts1.equals("200")) {
//
//                                                RequestQueue requestQueue = Volley.newRequestQueue(context);
//                                                StringRequest stringRequest = new StringRequest(Request.Method.POST, Veriables.url + "insertUpdate", new Response.Listener<String>() {
//                                                    @Override
//                                                    public void onResponse(String response) {
//                                                        Log.d("erjvbrob", response);
//                                                        try {
//                                                            JSONObject jsonObject = new JSONObject(response);
//                                                            String get_sts = jsonObject.getString("status");
//                                                            if (get_sts.equals("200")) {
//                                                                Toast.makeText(context, "Booking cancelled!", Toast.LENGTH_SHORT).show();
//                                                                dialogInterface.dismiss();
//                                                                arrayList.remove(position);
//                                                                notifyItemRemoved(position);
//                                                                notifyItemRangeChanged(position, arrayList.size());
//                                                            }
//                                                        } catch (JSONException e) {
//                                                            e.printStackTrace();
//                                                        }
//                                                    }
//                                                }, new Response.ErrorListener() {
//                                                    @Override
//                                                    public void onErrorResponse(VolleyError error) {
//
//                                                    }
//                                                }) {
//                                                    @Nullable
//                                                    @Override
//                                                    protected Map<String, String> getParams() {
//                                                        Map<String, String> params = new HashMap<>();
//                                                        params.put("tableName", "booking");
//                                                        params.put("id", arrayList.get(position).getBooking_id());
//                                                        params.put("bookingStatus", "4");
//                                                        params.put("bookingCancelTime", currentDateTime);
//                                                        params.put("act", "edit");
//                                                        return params;
//                                                    }
//                                                };
//                                                requestQueue.add(stringRequest);
//                                               }
//                                        } catch (JSONException e) {
//                                            e.printStackTrace();
//                                        }
//                                    },
//                                    error -> {
//
//                                    }) {
//                                @Nullable
//                                @Override
//                                protected Map<String, String> getParams() {
//                                    Map<String, String> params = new HashMap<>();
//                                    params.put("id", arrayList.get(position).getBooking_id());
//                                    return params;
//                                }
//                            };
//                            requestQueue1.add(stringRequest1);
//                        })
//                        .setNegativeButton("No", (dialogInterface, which) -> dialogInterface.dismiss())
//                        .create();
//
//                dialog.show();
//
//                // Title text bold and black
//                TextView alertTitle = dialog.findViewById(context.getResources().getIdentifier("alertTitle", "id", "android"));
//                if (alertTitle != null) {
//                    alertTitle.setTextColor(context.getResources().getColor(android.R.color.black));
//                    alertTitle.setTypeface(null, android.graphics.Typeface.BOLD);
//                }
//
//                // Message text black
//                TextView messageText = dialog.findViewById(android.R.id.message);
//                if (messageText != null) {
//                    messageText.setTextColor(context.getResources().getColor(android.R.color.black));
//                }
//
//                // Button text black
//                dialog.getButton(android.app.AlertDialog.BUTTON_POSITIVE).setTextColor(context.getResources().getColor(android.R.color.black));
//                dialog.getButton(android.app.AlertDialog.BUTTON_NEGATIVE).setTextColor(context.getResources().getColor(android.R.color.black));
//            }
//        });




    }

    @Override
    public int getItemCount() {
        return arrayList.size();
    }

    public static class holder extends RecyclerView.ViewHolder {

        TextView text,text1,text2,view_details,pick_from_drop_to;

        RelativeLayout relative_layout_booking_details1;

        public holder(@NonNull View itemView) {
            super(itemView);

            text=itemView.findViewById(R.id.text_layout_booking_details1);
            text1=itemView.findViewById(R.id.text1_layout_booking_details1);
            pick_from_drop_to=itemView.findViewById(R.id.pick_from_drop_to);
            relative_layout_booking_details1=itemView.findViewById(R.id.relative_layout_booking_details1);
            text2=itemView.findViewById(R.id.text2_layout_booking_details1);
            view_details=itemView.findViewById(R.id.text3_layout_booking_details1);
        }
    }
}
