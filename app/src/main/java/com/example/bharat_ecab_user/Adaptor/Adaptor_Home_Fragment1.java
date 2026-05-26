package com.example.bharat_ecab_user.Adaptor;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.location.Address;
import android.location.Geocoder;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.bharat_ecab_user.Model.Model_Home_Fragment1;
import com.example.bharat_ecab_user.Payment_Png;
import com.example.bharat_ecab_user.R;

import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.Random;

public class Adaptor_Home_Fragment1 extends RecyclerView.Adapter<Adaptor_Home_Fragment1.holder> {

    ArrayList<Model_Home_Fragment1> arrayList1;
    Context context;

    public Adaptor_Home_Fragment1(ArrayList<Model_Home_Fragment1> arrayList1, Context context) {
        Collections.reverse(arrayList1);
        this.arrayList1 = arrayList1;
        this.context = context;
    }

    @NonNull
    @Override
    public Adaptor_Home_Fragment1.holder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.layout_home_fragment1, parent, false);
        return new holder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull Adaptor_Home_Fragment1.holder holder, @SuppressLint("RecyclerView") int position) {

        holder.text1.setText("Car Type:  " + arrayList1.get(position).getText1());
        holder.time_text.setText(arrayList1.get(position).getTime() + "  Away");
        holder.distance_text.setText("Distance:  " + arrayList1.get(position).getDistance());
        holder.text_price.setText("Fare:  ₹" + arrayList1.get(position).getText_price());
        holder.textkm.setText("Distance:  " + arrayList1.get(position).getTextkm());

        // date format fix
        String inputDateStr = arrayList1.get(position).getText4();
        SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy", Locale.getDefault());
        try {
            Date inputDate = sdf.parse(inputDateStr);
            Calendar inputCal = Calendar.getInstance();
            inputCal.setTime(inputDate);
            Calendar today = Calendar.getInstance();
            if (inputCal.get(Calendar.YEAR) == today.get(Calendar.YEAR) &&
                    inputCal.get(Calendar.DAY_OF_YEAR) == today.get(Calendar.DAY_OF_YEAR)) {
                holder.text4.setText("Today (" + arrayList1.get(position).getText5() + ")");
            } else if (inputCal.get(Calendar.YEAR) == today.get(Calendar.YEAR) &&
                    inputCal.get(Calendar.DAY_OF_YEAR) == today.get(Calendar.DAY_OF_YEAR) + 1) {
                holder.text4.setText("Tomorrow (" + arrayList1.get(position).getText5() + ")");
            } else {
                holder.text4.setText(inputDateStr + " (" + arrayList1.get(position).getText5() + ")");
            }
        } catch (ParseException e) {
            holder.text4.setText(inputDateStr + " (" + arrayList1.get(position).getText5() + ")");
        }

        // Passenger count
        if (arrayList1.get(position).getText1().equals("SUV")) {
            holder.passengers.setText("Up to 5 Passenger");
        } else if (arrayList1.get(position).getText1().equals("Mini")) {
            holder.passengers.setText("Up to 3 Passenger");
        } else if (arrayList1.get(position).getText1().equals("Sedan")) {
            holder.passengers.setText("Up to 4 Passenger");
        } else if (arrayList1.get(position).getText1().equals("Inova Crista")) {
            holder.passengers.setText("Up to 6 Passenger");
        } else {
            holder.passengers.setVisibility(View.GONE);
        }

        holder.text2.setSelected(true);
        holder.text3.setSelected(true);

        holder.text_accept.setOnClickListener(v -> {
            String randomString = generateRandomString();
            String randomStringotp = generateRandomOTP();

            String dropLocation = arrayList1.get(position).getDrop_location();
            String pickLocation = arrayList1.get(position).getPick_location();
            String dropLocation1 = (dropLocation == null || dropLocation.isEmpty()) ?
                    arrayList1.get(position).getDriver_drop_location() : dropLocation;
            String pickLocation1 = (pickLocation == null || pickLocation.isEmpty()) ?
                    arrayList1.get(position).getDriver_pick_location() : pickLocation;

            try {
                Geocoder geocoder = new Geocoder(context, Locale.getDefault());

                // Pickup
                List<Address> pickAddresses = geocoder.getFromLocationName(pickLocation1, 1);
                List<Address> dropAddresses = geocoder.getFromLocationName(dropLocation1, 1);

                if (!pickAddresses.isEmpty() && !dropAddresses.isEmpty()) {
                    Address pickAddr = pickAddresses.get(0);
                    Address dropAddr = dropAddresses.get(0);

                    String fromCity = pickAddr.getLocality();
                    String fromState = pickAddr.getAdminArea();
                    String toCity = dropAddr.getLocality();
                    String toState = dropAddr.getAdminArea();

                    Log.d("CITY_STATE", "From: " + fromCity + ", " + fromState + " | To: " + toCity + ", " + toState);

                    Intent intent = new Intent(context, Payment_Png.class);
                    intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TASK);
                    intent.putExtra("pickLocation", pickLocation1);
                    intent.putExtra("dropLocation", dropLocation1);
                    intent.putExtra("fromName", fromCity);
                    intent.putExtra("fromStateName", fromState);
                    intent.putExtra("toName", toCity);
                    intent.putExtra("toStateName", toState);
                    intent.putExtra("km", arrayList1.get(position).getTextkm());
                    intent.putExtra("type", "driver");
                    intent.putExtra("date", arrayList1.get(position).getText4());
                    intent.putExtra("time", arrayList1.get(position).getText5());
                    intent.putExtra("vehicleType", arrayList1.get(position).getText1());
                    intent.putExtra("driverId", arrayList1.get(position).getDriverid());
                    intent.putExtra("bookingId", randomString);
                    intent.putExtra("startTripOtp", randomStringotp);
                    intent.putExtra("userNumber", arrayList1.get(position).getUser_mobile());
                    intent.putExtra("userName", arrayList1.get(position).getUser_name());
                    intent.putExtra("adminPercent", arrayList1.get(position).getAdmin_percent());
                    intent.putExtra("pricePerKm", arrayList1.get(position).getRate());
                    intent.putExtra("extraKmPrice", arrayList1.get(position).getExtraKmPrice());
                    intent.putExtra("wallet", arrayList1.get(position).getWallet());
                    intent.putExtra("price", arrayList1.get(position).getRate());
                    intent.putExtra("driverName", arrayList1.get(position).getDriverName());
                    intent.putExtra("driverNumber", arrayList1.get(position).getDriverNumber());
                    intent.putExtra("vehicleNumber", arrayList1.get(position).getVcl_no());
                    intent.putExtra("id", arrayList1.get(position).getId());
                    context.startActivity(intent);

                } else {
                    Toast.makeText(context, "Unable to get city/state from location.", Toast.LENGTH_SHORT).show();
                }

            } catch (IOException e) {
                e.printStackTrace();
                Toast.makeText(context, "Error while getting city/state", Toast.LENGTH_SHORT).show();
            }
        });
    }

    @Override
    public int getItemCount() {
        return arrayList1.size();
    }

    public class holder extends RecyclerView.ViewHolder {
        TextView passengers, text1, text2, text3, text4, text_accept, text_price, textkm, distance_text, time_text;

        public holder(@NonNull View itemView) {
            super(itemView);
            text1 = itemView.findViewById(R.id.car_type_home_layout1);
            passengers = itemView.findViewById(R.id.passengers);
            distance_text = itemView.findViewById(R.id.distance_text);
            time_text = itemView.findViewById(R.id.time_text);
            text2 = itemView.findViewById(R.id.text_pick_location_new_booking);
            text3 = itemView.findViewById(R.id.text_drop_location_new_booking);
            text4 = itemView.findViewById(R.id.text_time_date);
            text_accept = itemView.findViewById(R.id.accepet_btn_booking);
            text_price = itemView.findViewById(R.id.text_price_new_booking);
            textkm = itemView.findViewById(R.id.text_km_new_booking);
        }
    }

    private String generateRandomString() {
        Random random = new Random();
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 7; i++) sb.append(random.nextInt(10));
        for (int i = 0; i < 5; i++) {
            char letter = (char) ((random.nextBoolean() ? 'A' : 'a') + random.nextInt(26));
            sb.append(letter);
        }
        return sb.toString();
    }

    private String generateRandomOTP() {
        Random random = new Random();
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 6; i++) sb.append(random.nextInt(10));
        return sb.toString();
    }
}
