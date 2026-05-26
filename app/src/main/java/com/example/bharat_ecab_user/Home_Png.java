package com.example.bharat_ecab_user;

import static androidx.core.location.LocationManagerCompat.getCurrentLocation;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.location.Address;
import android.location.Geocoder;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Bundle;
import android.os.Looper;
import android.util.Log;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.Toast;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;
import com.google.android.gms.common.api.ResolvableApiException;
import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.location.LocationServices;
import com.google.android.gms.location.LocationSettingsRequest;
import com.google.android.gms.location.LocationSettingsResponse;
import com.google.android.gms.location.SettingsClient;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.google.android.material.bottomnavigation.BottomNavigationView;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

public class Home_Png extends AppCompatActivity {

    BottomNavigationView bottomNavigationView;

    private static final int LOCATION_PERMISSION_REQUEST_CODE = 1;
    private static final int REQUEST_CHECK_SETTINGS = 3;
    private LocationManager locationManager;
    private FusedLocationProviderClient fusedLocationClient;
    private String latLong;

    ProgressBar home_progress_bar;
    String userId;

    String get_wallet;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home_png);

        bottomNavigationView = findViewById(R.id.bottom_navigation);
        home_progress_bar = findViewById(R.id.home_progress_bar);
        SharedPreferences sharedPreferences = getSharedPreferences("UserPrefs", Context.MODE_PRIVATE);
        userId = sharedPreferences.getString("userId", null);


        get_user_data();
    }

    @Override
    protected void onResume() {
        super.onResume();
        bottom();
        get_user_data();
    }


    void get_user_data(){
        RequestQueue requestQueue2 = Volley.newRequestQueue(getApplicationContext());
        StringRequest stringRequest2 = new StringRequest(Request.Method.POST, Veriables.url + "getTableData", new Response.Listener<String>() {
            @Override
            public void onResponse(String response) {
                try {
                    JSONObject jsonObject = new JSONObject(response);
                    String get_sts = jsonObject.getString("status");

                    if (get_sts.equals("200")) {
                        String get_msz = jsonObject.getString("message");

                        JSONArray jsonArray = new JSONArray(get_msz);
                        for (int vl = 0; vl < jsonArray.length(); vl++) {
                            JSONObject jsonObject1 = jsonArray.getJSONObject(vl);

                            get_wallet  = jsonObject1.optString("wallet");


                            // Safe UI updat
                        }

                        bottom();
                    }

                } catch (JSONException e) {
                    e.printStackTrace();
                }
            }
        }, new Response.ErrorListener() {
            @Override
            public void onErrorResponse(VolleyError error) {
                Log.e("VolleyError", error.toString());
            }
        }) {
            @Nullable
            @Override
            protected Map<String, String> getParams() {
                Map<String, String> params = new HashMap<>();
                params.put("id", userId);
                params.put("tableName", "user");
                return params;
            }
        };

        requestQueue2.add(stringRequest2);
    }
    void bottom(){
        loadFragment(new HomeFragment());
        findViewById(R.id.fragment_container).setVisibility(View.GONE);

        bottomNavigationView.setVisibility(View.GONE);

        checkLocationPermission();

        bottomNavigationView.setOnItemSelectedListener(item -> {
            int itemId = item.getItemId();

            if (itemId == R.id.home) {
                loadFragment(new HomeFragment());
            } else if (itemId==R.id.plan_your_ride) {

                        Intent intent=new Intent(getApplicationContext(), Plan_Eide_Png.class);
                        intent.putExtra("wallet",get_wallet);
                        startActivity(intent);

            } else if (itemId == R.id.history) {
                startActivity(new Intent(getApplicationContext(), Booking_Detaills_Png.class));
            } else if (itemId == R.id.profile) {
                loadFragment(new ProfileFragment());
            }

            return true;
        });
    }

    private void loadFragment(Fragment fragment) {
        getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.fragment_container, fragment)
                .commit();
    }

    public void setBottomNavVisibility(boolean visible) {
        BottomNavigationView bottomNav = findViewById(R.id.bottom_navigation);
        View fragmentContainer = findViewById(R.id.fragment_container);

        if (visible) {
            // Show BottomNavigationView with animation
            bottomNav.animate()
                    .translationY(0)
                    .setDuration(300)
                    .start();

            // Shrink fragment container height
            fragmentContainer.animate()
                    .setDuration(300)
                    .withEndAction(() -> {
                        RelativeLayout.LayoutParams params = (RelativeLayout.LayoutParams) fragmentContainer.getLayoutParams();
                        params.addRule(RelativeLayout.ABOVE, R.id.bottom_navigation);
                        fragmentContainer.setLayoutParams(params);
                    })
                    .start();

        } else {
            // Hide BottomNavigationView with animation
            bottomNav.animate()
                    .translationY(bottomNav.getHeight())
                    .setDuration(300)
                    .start();

            // Expand fragment container to full screen
            fragmentContainer.animate()
                    .setDuration(300)
                    .withEndAction(() -> {
                        RelativeLayout.LayoutParams params = (RelativeLayout.LayoutParams) fragmentContainer.getLayoutParams();
                        params.removeRule(RelativeLayout.ABOVE);
                        fragmentContainer.setLayoutParams(params);
                    })
                    .start();
        }
    }


    private void checkLocationPermission() {
        if (ContextCompat.checkSelfPermission(this, android.Manifest.permission.ACCESS_FINE_LOCATION)
                != PackageManager.PERMISSION_GRANTED) {
            ActivityCompat.requestPermissions(this,
                    new String[]{android.Manifest.permission.ACCESS_FINE_LOCATION},
                    LOCATION_PERMISSION_REQUEST_CODE);

        } else {
            // ✅ Permission already granted
            checkLocationSettings();
        }

        // ✅ Regardless of permission, ensure UI is loaded
        // So app doesn't get stuck at progress bar
        new android.os.Handler(Looper.getMainLooper()).postDelayed(() -> {
            if (ContextCompat.checkSelfPermission(this, android.Manifest.permission.ACCESS_FINE_LOCATION)
                    != PackageManager.PERMISSION_GRANTED) {
                bottomNavigationView.setVisibility(View.VISIBLE);
                home_progress_bar.setVisibility(View.GONE);
                findViewById(R.id.fragment_container).setVisibility(View.VISIBLE);
                loadFragment(new HomeFragment());
            }
        }, 1500); // 1.5 sec delay, optional
    }



    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == LOCATION_PERMISSION_REQUEST_CODE) {
            if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                checkLocationSettings(); // Location mil gayi
            } else {
                // Location permission denied, but app will continue normally
                Toast.makeText(this, "Location permission denied. Showing default view.", Toast.LENGTH_SHORT).show();

                bottomNavigationView.setVisibility(View.VISIBLE);
                home_progress_bar.setVisibility(View.GONE);
                findViewById(R.id.fragment_container).setVisibility(View.VISIBLE);
                loadFragment(new HomeFragment());
            }
        }
    }


    private void checkLocationSettings() {
        LocationRequest locationRequest = LocationRequest.create()
                .setPriority(LocationRequest.PRIORITY_HIGH_ACCURACY)
                .setInterval(1000)
                .setFastestInterval(500);

        LocationSettingsRequest.Builder builder = new LocationSettingsRequest.Builder()
                .addLocationRequest(locationRequest);

        SettingsClient client = LocationServices.getSettingsClient(this);
        Task<LocationSettingsResponse> task = client.checkLocationSettings(builder.build());

        task.addOnSuccessListener(this, new OnSuccessListener<LocationSettingsResponse>() {
            @Override
            public void onSuccess(LocationSettingsResponse locationSettingsResponse) {
                getCurrentLocation();
            }
        });

        task.addOnFailureListener(this, new OnFailureListener() {
            @Override
            public void onFailure(@NonNull Exception e) {
                if (e instanceof ResolvableApiException) {
                    try {
                        ResolvableApiException resolvable = (ResolvableApiException) e;
                        resolvable.startResolutionForResult(Home_Png.this, REQUEST_CHECK_SETTINGS);
                    } catch (IntentSender.SendIntentException sendEx) {
                        // Ignore the error.
                    }
                }
            }
        });
    }


    @SuppressLint("MissingPermission")
    private void getCurrentLocation() {
        fusedLocationClient = LocationServices.getFusedLocationProviderClient(this);
        fusedLocationClient.getLastLocation()
                .addOnSuccessListener(location -> {
                    if (location != null) {
                        double latitude = location.getLatitude();
                        double longitude = location.getLongitude();
                        latLong = latitude + "," + longitude;

                        SharedPreferences prefs = getSharedPreferences("MyPrefs", MODE_PRIVATE);
                        prefs.edit().putString("latlong", latLong).apply();

                        // Start fetching address in background
                        new Thread(() -> {
                            Geocoder geocoder = new Geocoder(Home_Png.this, Locale.getDefault());
                            try {
                                List<Address> addresses = geocoder.getFromLocation(latitude, longitude, 1);
                                if (addresses != null && !addresses.isEmpty()) {
                                    String address = addresses.get(0).getAddressLine(0);
                                    runOnUiThread(() -> {

                                        bottomNavigationView.setVisibility(View.VISIBLE);
                                        home_progress_bar.setVisibility(View.GONE);
                                        findViewById(R.id.fragment_container).setVisibility(View.VISIBLE);
                                        loadFragment(new HomeFragment());
                                    });
                                } else {
                                    runOnUiThread(() ->
                                            Toast.makeText(Home_Png.this, "Unable to get address", Toast.LENGTH_SHORT).show()
                                    );
                                }
                            } catch (IOException e) {
                                e.printStackTrace();
                                runOnUiThread(() ->
                                        Toast.makeText(Home_Png.this, "Error fetching address", Toast.LENGTH_SHORT).show()
                                );
                            }
                        }).start();
                    } else {
                        Toast.makeText(this, "Location not available", Toast.LENGTH_SHORT).show();
                    }
                });
    }


}
