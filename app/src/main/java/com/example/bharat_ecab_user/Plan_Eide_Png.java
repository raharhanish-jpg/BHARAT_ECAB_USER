package com.example.bharat_ecab_user;

import static android.view.View.GONE;
import static android.view.View.VISIBLE;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.Manifest;
import android.annotation.SuppressLint;
import android.app.DatePickerDialog;
import android.app.TimePickerDialog;
import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.graphics.Color;
import android.location.Address;
import android.location.Geocoder;
import android.location.Location;
import android.location.LocationManager;
import android.os.Bundle;
import android.os.Looper;
import android.text.Editable;
import android.text.InputFilter;
import android.text.Spanned;
import android.text.TextWatcher;
import android.util.Log;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.AutoCompleteTextView;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.android.volley.RequestQueue;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;
import com.example.bharat_ecab_user.Adaptor.Adaptor_Vehicle_Type;
import com.example.bharat_ecab_user.Model.Model_Vehicle_Type;
import com.google.android.gms.common.api.ResolvableApiException;
import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.location.LocationCallback;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.location.LocationResult;
import com.google.android.gms.location.LocationServices;
import com.google.android.gms.location.LocationSettingsRequest;
import com.google.android.gms.location.LocationSettingsResponse;
import com.google.android.gms.location.SettingsClient;
import com.google.android.gms.maps.CameraUpdate;
import com.google.android.gms.maps.CameraUpdateFactory;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.OnMapReadyCallback;
import com.google.android.gms.maps.SupportMapFragment;
import com.google.android.gms.maps.model.BitmapDescriptor;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;
import com.google.android.gms.maps.model.Marker;
import com.google.android.gms.maps.model.MarkerOptions;
import com.google.android.gms.maps.model.Polyline;
import com.google.android.gms.maps.model.PolylineOptions;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.google.android.libraries.places.api.Places;
import com.google.android.libraries.places.api.model.AutocompletePrediction;
import com.google.android.libraries.places.api.model.Place;
import com.google.android.libraries.places.api.model.RectangularBounds;
import com.google.android.libraries.places.api.net.FetchPlaceRequest;
import com.google.android.libraries.places.api.net.FindAutocompletePredictionsRequest;
import com.google.android.libraries.places.api.net.PlacesClient;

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

import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;

import java.util.Map;
import java.util.Random;

public class Plan_Eide_Png extends AppCompatActivity implements OnMapReadyCallback {

    private ImageView back_press,dropdown_plan_ride,dropdown_plan_ride1;
    private GoogleMap mMap;
    String distanceText;

    private Marker startMarker;
    String type;
    private Marker endMarker;
    String formattedDate;

    ArrayList<Model_Vehicle_Type> arrayList;

    private PlacesClient placesClient;
    private boolean isFirstLocationUpdate = true;


    String get_mobile;


//    String get_perPrice;

    String toLatLngString="";
    String fromLatLngString="";
    String get_rate;

    private static final int LOCATION_PERMISSION_REQUEST_CODE = 1;
    private static final int REQUEST_CHECK_SETTINGS = 3;

    private Marker currentLocationMarker;

    EditText etRate;

    String fromDistrictName;
    String hikePercent="0";
    String toDistrictName;
    String fromStateName;
    String toStateName;

    AutoCompleteTextView etFrom,etTo;


    String get_name;
    private LatLng fromLatLng = null;
    private LatLng toLatLng = null;


    TextView btnSubmit,etDate,etTime,btnFind,car_type_text,option1,option2,option3,option4, option9, option10, option11, option12;

    String formattedTime;

    String car_type_id="0";

    private Polyline currentPolyline;

//    String totalPrice;

    String getdate;
    String get_wallet;

    private FusedLocationProviderClient fusedLocationProviderClient;

    String userId;

    String get_current_location="";

    String randomSixDigitNumber;

    NestedScrollView scl_my_rout;


    private Calendar fromDateCalendar;

    boolean isFromDateSelected = false;

    String get_cartyp;

    LinearLayout relative_ride_near_you,lnn_plane_ride,select_car_type,car_drop_down,option5;

    String get_random_number;

    ProgressBar plan_ride_progress_bar;

    String km_price;
    String extraPrice;

    String sedanKmPrice;

    String get_admin_percent;
    String inovaCriistaKmPrice;
    String suvKmPrice;
    String trevellerKmPrice;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_plan_eide_png);
        back_press = findViewById(R.id.back_press);
        etFrom = findViewById(R.id.etFrom);
        lnn_plane_ride = findViewById(R.id.lnn_plane_ride);
        etTo = findViewById(R.id.etTo);
        btnSubmit = findViewById(R.id.btnSubmit);
        etRate = findViewById(R.id.etRate);
        btnFind = findViewById(R.id.btnFind);
        etDate = findViewById(R.id.etDate);
        plan_ride_progress_bar = findViewById(R.id.plan_ride_progress_bar);
        etTime = findViewById(R.id.etTime);

        select_car_type = findViewById(R.id.select_car_type);
        car_type_text = findViewById(R.id.car_type_text);
        relative_ride_near_you = findViewById(R.id.relative_ride_near_you1);
        dropdown_plan_ride1 = findViewById(R.id.dropdown_plan_ride1);
        dropdown_plan_ride = findViewById(R.id.dropdown_plan_ride);
        scl_my_rout = findViewById(R.id.scl_my_rout);
        option1 = findViewById(R.id.option1);
        car_drop_down = findViewById(R.id.car_drop_down);
        option2 = findViewById(R.id.option2);
        option9 = findViewById(R.id.option9);
        option10 = findViewById(R.id.option10);
        option11 = findViewById(R.id.option11);
        option12 = findViewById(R.id.option12);
        option3 = findViewById(R.id.option3);
        option4 = findViewById(R.id.option4);
        option5 = findViewById(R.id.option5);
        SharedPreferences sharedPreferences = getSharedPreferences("UserPrefs", MODE_PRIVATE);
        userId = sharedPreferences.getString("userId",null);
        get_wallet=getIntent().getStringExtra("wallet");
        back_press.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onBackPressed();
            }
        });

        dropdown_plan_ride.setOnClickListener(v -> {

            String ttt=etRate.getText().toString();

            if (ttt.isEmpty()){
                Toast.makeText(this, "Please enter passengers first!", Toast.LENGTH_SHORT).show();
            }else {
                showVehicleTypePopup();
            }


        });

//        dropdown_plan_ride1.setOnClickListener(v -> {
//            // Hide dropdown
//            dropdown_plan_ride1.setVisibility(View.GONE);
//            car_drop_down.setVisibility(View.GONE);
//            dropdown_plan_ride.setVisibility(View.VISIBLE);
//        });

// All main car type options
        option1.setOnClickListener(v -> selectCarOption(option1.getText().toString()));
        option2.setOnClickListener(v -> selectCarOption(option2.getText().toString()));
        option3.setOnClickListener(v -> selectCarOption(option3.getText().toString()));
        option4.setOnClickListener(v -> selectCarOption(option4.getText().toString()));

// Toggle nested Traveller dropdown
        LinearLayout nestedSeaterOptions = findViewById(R.id.nestedSeaterOptions);
        option5.setOnClickListener(v -> {
            if (nestedSeaterOptions.getVisibility() == VISIBLE) {
                nestedSeaterOptions.setVisibility(GONE);
            } else {
                nestedSeaterOptions.setVisibility(VISIBLE);
            }
        });

// Nested Traveller Options
        option9.setOnClickListener(v -> selectCarOption(option9.getText().toString()));
        option10.setOnClickListener(v -> selectCarOption(option10.getText().toString()));
        option11.setOnClickListener(v -> selectCarOption(option11.getText().toString()));
        option12.setOnClickListener(v -> selectCarOption(option12.getText().toString()));




        InputFilter filter = new InputFilter() {
            @Override
            public CharSequence filter(CharSequence source, int start, int end,
                                       Spanned dest, int dstart, int dend) {
                try {
                    // Merge new input with existing text
                    String newVal = dest.toString().substring(0, dstart)
                            + source.toString().substring(start, end)
                            + dest.toString().substring(dend);

                    // Parse to integer and check upper limit
                    int input = Integer.parseInt(newVal);
                    if (input > 52) {
                        return "";
                    }
                } catch (NumberFormatException nfe) {
                    // Ignore parse errors
                }
                return null;  // Accept input if valid
            }
        };
        etRate.setFilters(new InputFilter[]{filter});
        etRate.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
                // Kuch nahi karna
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                // Kuch nahi karna
            }

            @Override
            public void afterTextChanged(Editable s) {
                car_type_text.setText("Car Type");

                String passengerStr = s.toString().trim();

                option1.setVisibility(VISIBLE);
                option2.setVisibility(VISIBLE);
                option3.setVisibility(VISIBLE);
                option4.setVisibility(VISIBLE);
                option5.setVisibility(VISIBLE); // Traveller wala

                if (!passengerStr.isEmpty()) {
                    try {
                        int passengerCount = Integer.parseInt(passengerStr);

                        if (passengerCount == 4) {
                            option1.setVisibility(GONE);
                        } else if (passengerCount == 5 || passengerCount == 6) {
                            option1.setVisibility(GONE);
                            option2.setVisibility(GONE);
                        } else if (passengerCount >= 7) {
                            option1.setVisibility(GONE);
                            option2.setVisibility(GONE);
                            option3.setVisibility(GONE);
                            option4.setVisibility(GONE);
                            // option5 visible hi rahega
                        }

                    } catch (NumberFormatException e) {
                        e.printStackTrace();
                    }
                }
            }
        });


        get_random_number=generateRandomString();

        // Load map
        SupportMapFragment mapFragment = (SupportMapFragment) getSupportFragmentManager()
                .findFragmentById(R.id.map);
        if (mapFragment != null) {
            mapFragment.getMapAsync(this);
        }


        if (ContextCompat.checkSelfPermission(Plan_Eide_Png.this, android.Manifest.permission.ACCESS_FINE_LOCATION)
                == PackageManager.PERMISSION_GRANTED){
            checkLocationSettings();
        } else {
            checkLocationPermission();
        }

        btnFind.setOnClickListener(v -> fetchAndDrawRoute());

        etDate.setOnClickListener(v ->
                showDatePickerDialog(etDate, new DatePickerDialog.OnDateSetListener() {
                    @Override
                    public void onDateSet(DatePicker view, int year, int month, int dayOfMonth) {
                        Calendar selectedCal = Calendar.getInstance();
                        selectedCal.set(year, month, dayOfMonth);
                        getdate = String.format(Locale.getDefault(), "%02d-%02d-%04d", dayOfMonth, month + 1, year);
                        etDate.setText(getdate);
                        etTime.setText("");
                    }
                })
        );

        // When user clicks on time field, check date first then show time picker accordingly
        etTime.setOnClickListener(v -> {
            if (etDate.getText().toString().trim().isEmpty()) {
                Toast.makeText(Plan_Eide_Png.this, "Please select date first", Toast.LENGTH_SHORT).show();
                return;
            }
            showTimePickerDialog(etTime);
        });


        btnSubmit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                if (fromLatLngString == null || toLatLngString == null ||
                        fromLatLngString.isEmpty() || toLatLngString.isEmpty()) {
                    Toast.makeText(getApplicationContext(), "LatLng not available", Toast.LENGTH_SHORT).show();
                    return;
                }
                // Convert LatLng string to double
                if (fromDistrictName == null || toDistrictName == null) {
                    Toast.makeText(getApplicationContext(), "Unable to get location name", Toast.LENGTH_SHORT).show();
                    return;
                }

                StringRequest userRequest = new StringRequest(com.android.volley.Request.Method.POST, Veriables.url + "getTableData",
                        userResponse -> {

                            Log.d("hecbi2ec2iejcbej",userResponse);

                            try {
                                JSONObject json = new JSONObject(userResponse);
                                if (json.getString("status").equals("200")) {
                                    String get_mssszzz=json.getString("message");

                                    JSONArray jsonArray11=new JSONArray(get_mssszzz);
                                    for (int vl=0;jsonArray11.length()>vl;vl++){
                                        JSONObject jsonObject11=jsonArray11.getJSONObject(vl);
                                        get_admin_percent=jsonObject11.getString("adminPercent");
                                    }
//                                  get_mobile = arr.getJSONObject(0).getString("mobile");
                                    btn_pay();
                                }
                            } catch (JSONException e) {
                                e.printStackTrace();
                            }
                        }, error -> {
                    Log.e("VolleyError", error.toString());
                }) {
                    @Nullable
                    @Override
                    protected Map<String, String> getParams() {
                        Map<String, String> params = new HashMap<>();
                        params.put("tableName", "admin");
                        return params;
                    }
                };
                Volley.newRequestQueue(getApplicationContext()).add(userRequest);




            }
        });
        if (!Places.isInitialized()) {
            Places.initialize(getApplicationContext(), "AIzaSyBVMVyYOuV4L_B6DvxIkDmCJxvwUFPvZQg"); // 🔁 Replace with your key
        }
        placesClient = Places.createClient(this);

        setupAutoComplete(etFrom, true);
        setupAutoComplete(etTo, false);

        getCurrentLocationLatLng(Plan_Eide_Png.this);
        Random random = new Random();
        randomSixDigitNumber = String.format("%06d", random.nextInt(1000000));

    }


    interface GeoCoordinatesCallback {
        void onSuccess(LatLng fromLatLng, LatLng toLatLng);
        void onFailure(String error);
    }

    private String getPureDistrictName(double latitude, double longitude) {
        Geocoder geocoder = new Geocoder(this, Locale.getDefault());
        try {
            List<Address> addresses = geocoder.getFromLocation(latitude, longitude, 1);
            if (addresses != null && !addresses.isEmpty()) {
                Address address = addresses.get(0);

                // Debug log to check what geocoder is returning
                Log.d("GeocoderDebug", "Locality: " + address.getLocality());
                Log.d("GeocoderDebug", "SubAdminArea: " + address.getSubAdminArea());
                Log.d("GeocoderDebug", "AdminArea: " + address.getAdminArea());
                Log.d("GeocoderDebug", "FeatureName: " + address.getFeatureName());
                Log.d("GeocoderDebug", "FullAddress: " + address.getAddressLine(0));

                // Prefer locality → subAdmin → admin
                String candidate = address.getLocality();
                if (candidate == null || candidate.trim().isEmpty()) {
                    candidate = address.getSubAdminArea();
                }
                if (candidate == null || candidate.trim().isEmpty()) {
                    candidate = address.getAdminArea();
                }

                String cleaned = cleanDistrictName(candidate);
                if (cleaned != null && !cleaned.trim().isEmpty()) {
                    return cleaned;
                }

                // Additional fallbacks for cases like Chandigarh where some fields are blank
                if (candidate == null || candidate.trim().isEmpty()) {
                    candidate = address.getSubLocality();
                }
                if (candidate == null || candidate.trim().isEmpty()) {
                    candidate = address.getFeatureName();
                }
                cleaned = cleanDistrictName(candidate);
                if (cleaned != null && !cleaned.trim().isEmpty()) {
                    return cleaned;
                }

                // Parse from full address line as a last resort
                String full = address.getAddressLine(0);
                if (full != null) {
                    // If Chandigarh appears anywhere, return it
                    if (full.toLowerCase(Locale.ROOT).contains("chandigarh")) {
                        return "Chandigarh";
                    }
                    // Split by comma and pick last meaningful token
                    String[] byComma = full.split(",");
                    for (int i = byComma.length - 1; i >= 0; i--) {
                        String token = cleanDistrictName(byComma[i]);
                        if (token != null && !token.trim().isEmpty()) {
                            return token;
                        }
                    }
                }

                return null;
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return null;
    }

    private static class PlaceParts {
        String city;
        String state;
        PlaceParts(String city, String state) { this.city = city; this.state = state; }
    }

    private PlaceParts getCityAndState(double latitude, double longitude) {
        Geocoder geocoder = new Geocoder(this, Locale.getDefault());
        try {
            List<Address> addresses = geocoder.getFromLocation(latitude, longitude, 1);
            if (addresses != null && !addresses.isEmpty()) {
                Address address = addresses.get(0);

                String rawCity = address.getLocality();
                if (rawCity == null || rawCity.trim().isEmpty()) rawCity = address.getSubAdminArea();
                if (rawCity == null || rawCity.trim().isEmpty()) rawCity = address.getAdminArea();
                if (rawCity == null || rawCity.trim().isEmpty()) rawCity = address.getSubLocality();
                if (rawCity == null || rawCity.trim().isEmpty()) rawCity = address.getFeatureName();
                String city = cleanDistrictName(rawCity);

                String state = address.getAdminArea();
                state = normalizeState(state, city);

                // If city is still blank, try deriving from other signals
                if (city == null || city.trim().isEmpty()) {
                    // If state equals Chandigarh/Delhi etc., set city from state name
                    String adminRaw = address.getAdminArea();
                    if (adminRaw != null && !adminRaw.trim().isEmpty()) {
                        String cleanedAdmin = cleanDistrictName(adminRaw);
                        if (cleanedAdmin.equalsIgnoreCase("Chandigarh") || cleanedAdmin.equalsIgnoreCase("Delhi")) {
                            city = cleanedAdmin;
                        }
                    }

                    // Parse from full address line
                    if (city == null || city.trim().isEmpty()) {
                        String full = address.getAddressLine(0);
                        if (full != null) {
                            if (full.toLowerCase(Locale.ROOT).contains("chandigarh")) {
                                city = "Chandigarh";
                            } else if (full.toLowerCase(Locale.ROOT).contains("delhi")) {
                                city = "Delhi";
                            } else {
                                String[] byComma = full.split(",");
                                for (int i = byComma.length - 1; i >= 0; i--) {
                                    String token = cleanDistrictName(byComma[i]);
                                    if (token != null && !token.trim().isEmpty()) {
                                        city = token;
                                        break;
                                    }
                                }
                            }
                        }
                    }
                }

                if (state == null || state.trim().isEmpty()) {
                    // If we have a city but no state, default per your rule
                    if (city != null && !city.trim().isEmpty()) {
                        state = normalizeState("", city);
                    } else {
                        state = null;
                    }
                }

                return new PlaceParts(city, state);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return null;
    }

    private String normalizeState(String state, String city) {
        if (state == null) state = "";
        String s = state.trim();
        // If union territory or NCT or similar, default to India per requirement
        if (s.equalsIgnoreCase("Delhi") || s.equalsIgnoreCase("NCT of Delhi") ||
                s.equalsIgnoreCase("National Capital Territory of Delhi") ||
                s.equalsIgnoreCase("Chandigarh") ||
                s.equalsIgnoreCase("Jammu and Kashmir") || // UT since 2019
                s.equalsIgnoreCase("Ladakh") ||
                s.equalsIgnoreCase("Andaman and Nicobar Islands") ||
                s.equalsIgnoreCase("Puducherry") || s.equalsIgnoreCase("Pondicherry") ||
                s.equalsIgnoreCase("Dadra and Nagar Haveli and Daman and Diu") ||
                s.equalsIgnoreCase("Dadra and Nagar Haveli") || s.equalsIgnoreCase("Daman and Diu") ||
                s.equalsIgnoreCase("Lakshadweep")) {
            return "India";
        }

        // If state is blank but city is present, still default to India for Delhi-like cases
        if ((s.isEmpty()) && city != null && !city.trim().isEmpty()) {
            return "India";
        }

        return s;
    }

    private String cleanDistrictName(String input) {
        if (input == null) return "";

        // Normalize common admin suffixes/prefixes
        String cleaned = input
                .replaceAll("(?i)\u200E", "") // remove LRM if present
                .replaceAll("(?i)\n", " ")
                .replaceAll("(?i)\r", " ")
                .replaceAll("\\s+", " ")
                .trim();

        // Remove admin/governance tokens anywhere
        cleaned = cleaned.replaceAll("(?i)\\b(DMC|MC|Municipal|Municipality|Municipal Corporation|Council|Corporation|Nagar Nigam|Nagar Palika|District|Tehsil|Taluka)\\b", "").trim();

        // If tokens were at ends leaving extra spaces
        cleaned = cleaned.replaceAll("\\s+", " ").trim();

        // For inputs like "UT Chandigarh" or "Chandigarh UT"
        cleaned = cleaned.replaceAll("(?i)\\b(UT|U\\.?T\\. )\\b", "").trim();

        // If still multiple words, prefer the last meaningful token for Indian addresses
        // e.g., "Sector 17 Chandigarh" -> "Chandigarh"; "DMC Chandigarh" -> "Chandigarh"
        String[] tokens = cleaned.split(" ");
        for (int i = tokens.length - 1; i >= 0; i--) {
            String token = tokens[i].trim();
            if (!token.isEmpty()) {
                return token;
            }
        }
        return cleaned;
    }

    private void setupAutoComplete(AutoCompleteTextView autoTextView, boolean isFrom) {
        autoTextView.setThreshold(1);

        autoTextView.addTextChangedListener(new TextWatcher() {
            @Override public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            @Override public void afterTextChanged(Editable s) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                if (!s.toString().isEmpty()) {
                    // Bounds for India
                    RectangularBounds bounds = RectangularBounds.newInstance(
                            new LatLng(6.5546079, 68.1113787),     // Southwest corner
                            new LatLng(35.6745457, 97.395561)      // Northeast corner
                    );

                    FindAutocompletePredictionsRequest request = FindAutocompletePredictionsRequest.builder()
                            .setCountries("IN") // Only show Indian addresses
                            .setLocationBias(bounds) // Optional: helps restrict to India
                            .setQuery(s.toString())
                            .build();

                    placesClient.findAutocompletePredictions(request)
                            .addOnSuccessListener(response -> {
                                List<String> suggestions = new ArrayList<>();
                                for (AutocompletePrediction prediction : response.getAutocompletePredictions()) {
                                    suggestions.add(prediction.getFullText(null).toString());
                                }

                                ArrayAdapter<String> adapter = new ArrayAdapter<>(Plan_Eide_Png.this,
                                        android.R.layout.simple_dropdown_item_1line, suggestions);
                                autoTextView.setAdapter(adapter);
                                adapter.notifyDataSetChanged();
                            });
                }
            }
        });
        autoTextView.setOnItemClickListener((parent, view, position, id) -> {
            String selectedPlace = (String) parent.getItemAtPosition(position);

            FindAutocompletePredictionsRequest request = FindAutocompletePredictionsRequest.builder()
                    .setQuery(selectedPlace)
                    .setCountries("IN")
                    .build();

            placesClient.findAutocompletePredictions(request)
                    .addOnSuccessListener(response -> {
                        if (!response.getAutocompletePredictions().isEmpty()) {
                            String placeId = response.getAutocompletePredictions().get(0).getPlaceId();
                            FetchPlaceRequest placeRequest = FetchPlaceRequest.builder(placeId, List.of(Place.Field.LAT_LNG)).build();

                            placesClient.fetchPlace(placeRequest)
                                    .addOnSuccessListener(fetchPlaceResponse -> {
                                        LatLng latLng = fetchPlaceResponse.getPlace().getLatLng();
                                        if (latLng != null) {
                                            if (isFrom) {
                                                fromLatLng = latLng;
                                            } else {
                                                toLatLng = latLng;
                                            }
                                        }
                                    });
                        }
                    });
        });
    }
    private void selectCarOption(String carType) {
        car_type_text.setText(carType);
        // Hide all dropdowns
        car_drop_down.setVisibility(GONE);
        dropdown_plan_ride1.setVisibility(GONE);
        dropdown_plan_ride.setVisibility(VISIBLE);

        // Also hide nested if visible
        LinearLayout nestedSeaterOptions = findViewById(R.id.nestedSeaterOptions);
        nestedSeaterOptions.setVisibility(GONE);
    }


    void btn_pay() {
//        String distanceText = etKM.getText().toString().trim();
        formattedTime = etTime.getText().toString().trim();
        String get_etdate = etDate.getText().toString().trim();

        try {
            // Input format (jo currently aa rahi hai)
            SimpleDateFormat inputFormat = new SimpleDateFormat("dd-MM-yyyy");
            // Output format (jo chahiye)
            SimpleDateFormat outputFormat = new SimpleDateFormat("yyyy-MM-dd");

            // Parse karke format change kar
            Date date = inputFormat.parse(get_etdate);
            formattedDate = outputFormat.format(date);

            // Ab yaha tumhare paas final string hai
            Log.d("FormattedDate", formattedDate); // 2025-09-29

        } catch (Exception e) {
            e.printStackTrace();
        }
        StringRequest userRequest1 = new StringRequest(com.android.volley.Request.Method.POST, Veriables.url + "checkHikeDrop",
                userResponse -> {

                    Log.d("wjhevciwendieevd2ied",userResponse);
                    try {
                        JSONObject json = new JSONObject(userResponse);
                        if (json.getString("status").equals("200")) {
                            hikePercent=json.getString("percentage");
                            type=json.getString("type");
                        }else {
                            hikePercent="0";
                        }


        RequestQueue requestQueue = Volley.newRequestQueue(getApplicationContext());

        StringRequest stringRequest = new StringRequest(com.android.volley.Request.Method.POST, Veriables.url+"getKmPrice",
                response -> {
                    Log.d("Response_log_km", response);

                    try {
                        JSONObject jsonObject = new JSONObject(response);
                        String get_sts = jsonObject.getString("status");

                        if (get_sts.equals("200")) {
                                String get_data = jsonObject.getString("message");

                            JSONArray jsonArray1=new JSONArray(get_data);
                            for (int vl=0;jsonArray1.length()>vl;vl++){
                                JSONObject jsonObject1=jsonArray1.getJSONObject(vl);
                                km_price = jsonObject1.getString("price");
                                extraPrice = jsonObject1.getString("extraPrice");
                                distanceText = jsonObject1.getString("km");
                            }

                            get_rate = etRate.getText().toString().trim();

                            String get_ettime = etTime.getText().toString().trim();
                            String get_etfrom = etFrom.getText().toString().trim();
                            String get_etto = etTo.getText().toString().trim();
                            get_cartyp = car_type_text.getText().toString().trim();
                            // Set price per k
                            // Validation
                            if (get_ettime.isEmpty() || get_etto.isEmpty() || get_etdate.isEmpty() || get_rate.isEmpty()) {
                                Toast.makeText(Plan_Eide_Png.this, "Please fill all required fields!", Toast.LENGTH_SHORT).show();
                                return;
                            } else if (get_cartyp.equals("Car Type")) {
                                Toast.makeText(Plan_Eide_Png.this, "Select your car type!", Toast.LENGTH_SHORT).show();
                                return;
                            }else {



                            StringRequest userRequest = new StringRequest(com.android.volley.Request.Method.POST, Veriables.url + "getTableData",
                                    userResponse1 -> {

                                        Log.d("hecbi2ec2iejcbej",userResponse1);
                                        try {
                                            JSONObject json1 = new JSONObject(userResponse1);
                                            if (json1.getString("status").equals("200")) {
                                                String get_mssszzz=json1.getString("message");

                                                JSONArray jsonArray11=new JSONArray(get_mssszzz);
                                                for (int vl=0;jsonArray11.length()>vl;vl++){
                                                    JSONObject jsonObject11=jsonArray11.getJSONObject(vl);
                                                    get_mobile=jsonObject11.getString("mobile");
                                                    get_name=jsonObject11.getString("name");
                                                }

                                                Intent intent=new Intent(getApplicationContext(), Payment_Png.class);
                                                intent.putExtra("pickLocation",fromLatLngString);
                                                intent.putExtra("dropLocation",toLatLngString);
                                                intent.putExtra("passenger",get_rate);
                                                intent.putExtra("km",distanceText);
                                                intent.putExtra("date",getdate);
                                                intent.putExtra("time",formattedTime);
                                                intent.putExtra("vehicleType",get_cartyp);
                                                intent.putExtra("bookingId",get_random_number);
                                                intent.putExtra("startTripOtp",randomSixDigitNumber);
                                                intent.putExtra("userNumber",get_mobile);
                                                intent.putExtra("userName",get_name);
                                                intent.putExtra("adminPercent",get_admin_percent);
                                                intent.putExtra("fromName",fromDistrictName);
                                                intent.putExtra("toName",toDistrictName);
                                                intent.putExtra("fromStateName",fromStateName);
                                                intent.putExtra("toStateName",toStateName);


                                                int price = Integer.parseInt(km_price);
                                                int hike = Integer.parseInt(hikePercent);

                                                if (hike != 0) {
                                                    if (type.equalsIgnoreCase("hike")) {
                                                        price = price + (price * hike / 100);
                                                    } else if (type.equalsIgnoreCase("drop")) {
                                                        price = price - (price * hike / 100);
                                                    }
                                                }

                                                String finalPrice = String.valueOf(price);
                                                intent.putExtra("pricePerKm", finalPrice);
//                                                intent.putExtra("hike",hikePercent);
                                                intent.putExtra("extraKmPrice",extraPrice);
                                                intent.putExtra("wallet",get_wallet);
                                                intent.putExtra("type","user");
                                                startActivity(intent);
//                                                            get_mobile = arr.getJSONObject(0).getString("mobile");


                                            }
                                        } catch (JSONException e) {
                                            e.printStackTrace();
                                        }
                                    }, error -> {
                                Log.e("VolleyError", error.toString());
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
                            Volley.newRequestQueue(getApplicationContext()).add(userRequest);

                            }
                        }else {
                            Toast.makeText(this, "Cab not available for this destination, kindly search partner directly or contact admin.", Toast.LENGTH_SHORT).show();
                        }

                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                },
                error -> {
                    Log.e("VolleyError", error.toString());
                    Toast.makeText(Plan_Eide_Png.this, "Network error occurred", Toast.LENGTH_SHORT).show();
                }) {
            @Nullable
            @Override
            protected Map<String, String> getParams() {
                Map<String, String> params = new HashMap<>();
                params.put("from",fromDistrictName );
                params.put("to",toDistrictName );
                params.put("fromState",fromStateName );
                params.put("toState",toStateName );
                params.put("vehicleType",car_type_id );
                return params;
            }
        };

        requestQueue.add(stringRequest);

                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                }, error -> {
            Log.e("VolleyError", error.toString());
        }) {
            @Nullable
            @Override
            protected Map<String, String> getParams() {
                Map<String, String> params = new HashMap<>();
                params.put("date", formattedDate);
                params.put("fromCity", fromDistrictName);
                return params;
            }
        };
        Volley.newRequestQueue(getApplicationContext()).add(userRequest1);
    }

    @Override
    public void onMapReady(GoogleMap googleMap) {
        mMap = googleMap;

        mMap.getUiSettings().setZoomControlsEnabled(true);

        if (ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION) == PackageManager.PERMISSION_GRANTED
                || ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_COARSE_LOCATION) == PackageManager.PERMISSION_GRANTED) {

            mMap.setMyLocationEnabled(true);
            mMap.getUiSettings().setMyLocationButtonEnabled(true);

            mMap.setOnMyLocationChangeListener(location -> {
                LatLng latLng = new LatLng(location.getLatitude(), location.getLongitude());

                if (isFirstLocationUpdate) {
                    mMap.animateCamera(CameraUpdateFactory.newLatLngZoom(latLng, 17));
                    isFirstLocationUpdate = false;
                }
            });
        }
    }
    private void checkLocationPermission() {
        if (ContextCompat.checkSelfPermission(this, android.Manifest.permission.ACCESS_FINE_LOCATION)
                != PackageManager.PERMISSION_GRANTED) {
            ActivityCompat.requestPermissions(this,
                    new String[]{android.Manifest.permission.ACCESS_FINE_LOCATION},
                    LOCATION_PERMISSION_REQUEST_CODE);
        } else {
            checkLocationSettings();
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
                        resolvable.startResolutionForResult(Plan_Eide_Png.this, REQUEST_CHECK_SETTINGS);
                    } catch (IntentSender.SendIntentException sendEx) {
                        // Ignore the error.
                    }
                }
            }
        });
    }

    @SuppressLint("MissingPermission")
    private void getCurrentLocation() {
        // FusedLocationProviderClient instance
        FusedLocationProviderClient fusedLocationClient = LocationServices.getFusedLocationProviderClient(this);

        fusedLocationClient.getLastLocation().addOnSuccessListener(this, new OnSuccessListener<Location>() {
            @Override
            public void onSuccess(Location location) {

                if (location != null) {

                    getAddressFromLocation(location);


                } else {
                    requestNewLocation(fusedLocationClient);
                }
            }
        }).addOnFailureListener(e -> {
            // Handle the error if location retrieval fails
            Toast.makeText(Plan_Eide_Png.this, "Failed to get location: " + e.getMessage(), Toast.LENGTH_SHORT).show();
        });
    }

    @SuppressLint("MissingPermission")
    private void requestNewLocation(FusedLocationProviderClient fusedLocationClient) {
        // Create a new LocationRequest
        LocationRequest locationRequest = LocationRequest.create()
                .setPriority(LocationRequest.PRIORITY_HIGH_ACCURACY)
                .setInterval(2000)
                .setFastestInterval(1000)
                .setNumUpdates(1); // Get only one update

        LocationCallback locationCallback = new LocationCallback() {
            @Override
            public void onLocationResult(LocationResult locationResult) {
                Location location = locationResult.getLastLocation();
                if (location != null) {

                    getAddressFromLocation(location);
                } else {
                    // Handle case where location is still null
                    Toast.makeText(Plan_Eide_Png.this, "Unable to get location", Toast.LENGTH_SHORT).show();
                }
            }
        };

        // Request location updates
        fusedLocationClient.requestLocationUpdates(locationRequest, locationCallback, Looper.getMainLooper());
    }

    private void getAddressFromLocation(Location location) {
        Geocoder geocoder = new Geocoder(this, Locale.getDefault());
        try {
            List<Address> addresses = geocoder.getFromLocation(location.getLatitude(), location.getLongitude(), 1);

            addCurrentLocationMarker(location);

            if (addresses != null && !addresses.isEmpty()) {
                Address address = addresses.get(0);
                String addressText = address.getAddressLine(0);
//                etFrom.setText(get_current_location);

            } else {
                // add_txt.setText("Location: Address not found");
            }


        } catch (IOException e) {
            e.printStackTrace();
            //add_txt.setText("Location: Unable to get address");
        }
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == LOCATION_PERMISSION_REQUEST_CODE) {
            if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                checkLocationSettings();
            } else {
                finishAffinity();
                Toast.makeText(this, "Location permission denied", Toast.LENGTH_SHORT).show();
            }
        }
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == REQUEST_CHECK_SETTINGS) {
            if (resultCode == RESULT_OK) {
                // GPS settings changed, try to get the current location again
                getCurrentLocation();
            } else {
                finish();
                Toast.makeText(this, "GPS is required for this app", Toast.LENGTH_SHORT).show();
            }
        }
    }

    private void addCurrentLocationMarker(Location location) {
        LatLng latLng = new LatLng(location.getLatitude(), location.getLongitude());
        BitmapDescriptor customIcon = BitmapDescriptorFactory.defaultMarker();
        MarkerOptions markerOptions = new MarkerOptions()
                .position(latLng)
                .title("Current Location")
                .icon(customIcon);

        mMap.moveCamera(CameraUpdateFactory.newLatLngZoom(latLng, 15));
    }

    private void getLatLngFromAddress(String address, GeoCoordinatesCallback callback) {
        Geocoder geocoder = new Geocoder(this, Locale.getDefault());
        try {
            List<Address> addresses = geocoder.getFromLocationName(address, 1);
            if (addresses != null && !addresses.isEmpty()) {
                Address location = addresses.get(0);
                LatLng latLng = new LatLng(location.getLatitude(), location.getLongitude());
                callback.onSuccess(latLng, null); // Use second call later
            } else {
                callback.onFailure("Address not found: " + address);
                scl_my_rout.setVisibility(VISIBLE);
                plan_ride_progress_bar.setVisibility(GONE);
            }
        } catch (IOException e) {
            e.printStackTrace();
            callback.onFailure("Geocoder error: " + e.getMessage());
        }
    }
    public void fetchAndDrawRoute() {
        plan_ride_progress_bar.setVisibility(VISIBLE);
        scl_my_rout.setVisibility(GONE);
        String getstring=etFrom.getText().toString();
        String fromAddress;

        if (getstring.isEmpty()){
            fromAddress=get_current_location;
        }else {
            fromAddress= etFrom.getText().toString().trim();
        }

        String toAddress = etTo.getText().toString().trim();

        if (fromAddress.isEmpty() || toAddress.isEmpty()) {
            plan_ride_progress_bar.setVisibility(GONE);
            scl_my_rout.setVisibility(VISIBLE);
            Toast.makeText(this, "Please enter both locations", Toast.LENGTH_SHORT).show();
            return;
        }
        getLatLngFromAddress(fromAddress, new GeoCoordinatesCallback() {
            @Override
            public void onSuccess(LatLng fromLatLng, LatLng unused) {
                getLatLngFromAddress(fromAddress, new GeoCoordinatesCallback() {
                    @Override
                    public void onSuccess(LatLng fromLatLng, LatLng unused) {
                        fromLatLngString = fromLatLng.latitude + "," + fromLatLng.longitude;


                        getLatLngFromAddress(toAddress, new GeoCoordinatesCallback() {
                            @Override
                            public void onSuccess(LatLng toLatLng, LatLng unused) {

                                // TO lat/lng string
                                toLatLngString = toLatLng.latitude + "," + toLatLng.longitude;

                                String[] fromParts = fromLatLngString.split(",");
                                String[] toParts = toLatLngString.split(",");

                                double fromLat = Double.parseDouble(fromParts[0].trim());
                                double fromLng = Double.parseDouble(fromParts[1].trim());
                                double toLat = Double.parseDouble(toParts[0].trim());
                                double toLng = Double.parseDouble(toParts[1].trim());

                                // Get city and state names
                                PlaceParts fromPartsCityState = getCityAndState(fromLat, fromLng);
                                PlaceParts toPartsCityState = getCityAndState(toLat, toLng);

                                fromDistrictName = (fromPartsCityState != null) ? fromPartsCityState.city : null;
                                toDistrictName = (toPartsCityState != null) ? toPartsCityState.city : null;
                                fromStateName = (fromPartsCityState != null) ? fromPartsCityState.state : null;
                                toStateName = (toPartsCityState != null) ? toPartsCityState.state : null;

                                if (fromDistrictName == null || toDistrictName == null) {
                                    Toast.makeText(getApplicationContext(), "Unable to get location name", Toast.LENGTH_SHORT).show();
                                    return;
                                }
                                RequestQueue requestQueue= Volley.newRequestQueue(getApplicationContext());
                                StringRequest stringRequest=new StringRequest(com.android.volley.Request.Method.POST, Veriables.url + "routeCheck", new com.android.volley.Response.Listener<String>() {
                                    @Override
                                    public void onResponse(String response) {

                                        try {
                                            JSONObject jsonObject=new JSONObject(response);

                                            Log.d("jhdsvcuywc",fromDistrictName+", "+fromStateName+", "+toDistrictName+", "+toStateName);

                                            String get_sts=jsonObject.getString("status");
                                            if (get_sts.equals("200")){
                                                drawRoute(fromLatLng, toLatLng);
                                                lnn_plane_ride.setVisibility(VISIBLE);
                                                plan_ride_progress_bar.setVisibility(GONE);
                                                scl_my_rout.setVisibility(VISIBLE);

//                                                JSONArray vehicleArray = jsonObject.getJSONArray("vehicleData");
//                                                for (int i = 0; i < vehicleArray.length(); i++) {
//                                                    JSONObject vehicleObj = vehicleArray.getJSONObject(i);
//                                                    String vId = vehicleObj.getString("id");
//                                                    String vName = vehicleObj.getString("name");
//                                                    String vPassenger = vehicleObj.getString("noOfPassenger");
//
//                                                }

                                            }else{
                                                Toast.makeText(getApplicationContext(), "Cab not available for this destination, kindly search partner directly or contact admin.", Toast.LENGTH_SHORT).show();
                                                plan_ride_progress_bar.setVisibility(GONE);
                                                scl_my_rout.setVisibility(VISIBLE);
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
                                        params.put("from",fromDistrictName );
                                        params.put("to",toDistrictName );
                                        params.put("fromState",fromStateName );
                                        params.put("toState",toStateName );
                                        return params;
                                    }
                                };requestQueue.add(stringRequest);

                                // Draw route


                                // Show both


                                // ✅ Ab yeh dono variables available hain:
                                // fromLatLngString  --> "28.61,77.20"
                                // toLatLngString    --> "28.70,77.10"
                            }
                            @Override
                            public void onFailure(String error) {
                                Toast.makeText(Plan_Eide_Png.this, error, Toast.LENGTH_SHORT).show();
                            }
                        });
                    }

                    @Override
                    public void onFailure(String error) {
                        Toast.makeText(Plan_Eide_Png.this, error, Toast.LENGTH_SHORT).show();
                    }
                });



            }

            @Override
            public void onFailure(String error) {
                Toast.makeText(Plan_Eide_Png.this, error, Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void drawRoute(LatLng origin, LatLng destination) {
        String url = "https://maps.googleapis.com/maps/api/directions/json?origin=" +
                origin.latitude + "," + origin.longitude
                +       "&mode=driving"
                +       "&alternatives=false"
                +       "&avoid=tolls|highways|ferries" // optional if you want to avoid long highways/tolls
                +       "&destination=" + destination.latitude + "," + destination.longitude +
                "&key=AIzaSyBVMVyYOuV4L_B6DvxIkDmCJxvwUFPvZQg";  // Replace with your actual API key

        OkHttpClient client = new OkHttpClient();

        okhttp3.Request request = new Request.Builder()
                .url(url)
                .build();

        client.newCall(request).enqueue(new Callback() {
            @Override
            public void onFailure(Call call, IOException e) {
                e.printStackTrace();
            }
            @Override
            public void onResponse(Call call, Response response) throws IOException {
                if (!response.isSuccessful()) {
                    Log.e("Route", "Unexpected code " + response);
                    return;
                }

                String jsonData = response.body().string();

                try {
                    JSONObject jsonObject = new JSONObject(jsonData);
                    JSONArray routes = jsonObject.getJSONArray("routes");

                    if (routes.length() > 0) {
                        JSONObject route = routes.getJSONObject(0);
                        JSONObject overviewPolyline = route.getJSONObject("overview_polyline");
                        String encodedPoints = overviewPolyline.getString("points");

                        JSONObject leg = route.getJSONArray("legs").getJSONObject(0);
                        JSONObject distanceObj = leg.getJSONObject("distance");
//                        distanceText = distanceObj.getString("text"); // Example: "4.5 km" or "850 m"

//                        etKM.setText(distanceText);

                        List<LatLng> decodedPath = decodePolyline(encodedPoints);

                        runOnUiThread(() -> {



                            runOnUiThread(() -> {

                                if (currentPolyline != null) {
                                    currentPolyline.remove();
                                }

                                // Add new polyline and keep reference
                                currentPolyline = mMap.addPolyline(new PolylineOptions()
                                        .addAll(decodedPath)
                                        .width(10)
                                        .color(Color.BLUE)
                                        .geodesic(true));
                                if (startMarker != null) startMarker.remove();
                                if (endMarker != null) endMarker.remove();

                                startMarker = mMap.addMarker(new MarkerOptions()
                                        .position(origin)
                                        .title("Start Location")
                                        .icon(BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_GREEN)));

                                endMarker = mMap.addMarker(new MarkerOptions()
                                        .position(destination)
                                        .title("Destination")
                                        .icon(BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_RED)));


// ✅ Automatically adjust zoom and position
                                LatLngBounds.Builder builder = new LatLngBounds.Builder();
                                for (LatLng point : decodedPath) {
                                    builder.include(point);
                                }
                                LatLngBounds bounds = builder.build();

                                int padding = 150; // Padding from edges (pixels)
                                CameraUpdate cu = CameraUpdateFactory.newLatLngBounds(bounds, padding);
                                mMap.animateCamera(cu);

                            });


                        });
                    } else {
                        Log.e("Route", "No route found.");
                    }

                } catch (JSONException e) {
                    e.printStackTrace();
                }
            }

        });
    }
    private List<LatLng> decodePolyline(String encoded) {
        List<LatLng> poly = new ArrayList<>();
        int index = 0, len = encoded.length();
        int lat = 0, lng = 0;

        while (index < len) {
            int b, shift = 0, result = 0;
            do {
                b = encoded.charAt(index++) - 63;
                result |= (b & 0x1f) << shift;
                shift += 5;
            } while (b >= 0x20);
            int dlat = ((result & 1) != 0 ? ~(result >> 1) : (result >> 1));
            lat += dlat;

            shift = 0;
            result = 0;
            do {
                b = encoded.charAt(index++) - 63;
                result |= (b & 0x1f) << shift;
                shift += 5;
            } while (b >= 0x20);
            int dlng = ((result & 1) != 0 ? ~(result >> 1) : (result >> 1));
            lng += dlng;

            LatLng p = new LatLng((((double) lat / 1E5)),
                    (((double) lng / 1E5)));
            poly.add(p);
        }
        return poly;
    }



    private void showDatePickerDialog(final TextView dateTextView, DatePickerDialog.OnDateSetListener listener) {
        Calendar calendar = Calendar.getInstance();
        long today = calendar.getTimeInMillis();
        calendar.add(Calendar.DAY_OF_MONTH, 1);
        long tomorrow = calendar.getTimeInMillis();
        // Reset calendar to today for default date in picker
        calendar.add(Calendar.DAY_OF_MONTH, -1);
        int year = calendar.get(Calendar.YEAR);
        int month = calendar.get(Calendar.MONTH);
        int day = calendar.get(Calendar.DAY_OF_MONTH);

        DatePickerDialog datePickerDialog = new DatePickerDialog(
                Plan_Eide_Png.this, listener, year, month, day);
        datePickerDialog.getDatePicker().setMinDate(today);
//        datePickerDialog.getDatePicker().setMaxDate(tomorrow);
        datePickerDialog.show();
    }

    // Time picker dialog with restriction for today's date
    private void showTimePickerDialog(TextView timeTextView) {
        final Calendar currentTime = Calendar.getInstance();
        int hour = currentTime.get(Calendar.HOUR_OF_DAY);
        int minute = currentTime.get(Calendar.MINUTE);

        TimePickerDialog timePickerDialog = new TimePickerDialog(
                Plan_Eide_Png.this,
                (view, selectedHour, selectedMinute) -> {
                    try {
                        // Parse selected date
                        String dateStr = etDate.getText().toString(); // format: dd-MM-yyyy
                        SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy", Locale.getDefault());
                        sdf.setLenient(false);
                        Date selectedDate = sdf.parse(dateStr);

                        // Build Calendar object for selected full date and time
                        Calendar selectedDateTime = Calendar.getInstance();
                        selectedDateTime.setTime(selectedDate);
                        selectedDateTime.set(Calendar.HOUR_OF_DAY, selectedHour);
                        selectedDateTime.set(Calendar.MINUTE, selectedMinute);
                        selectedDateTime.set(Calendar.SECOND, 0);
                        selectedDateTime.set(Calendar.MILLISECOND, 0);

                        // Get now + 2 hours
                        Calendar nowPlusTwoHours = Calendar.getInstance();
                        nowPlusTwoHours.add(Calendar.HOUR_OF_DAY, 2);

                        // Compare complete datetime
                        if (selectedDateTime.before(nowPlusTwoHours)) {
                            Toast.makeText(Plan_Eide_Png.this, "Please select a time at least 2 hours from now.", Toast.LENGTH_SHORT).show();
                            showTimePickerDialog(timeTextView); // Re-open dialog
                            return;
                        }

                        //
                        String amPm;
                        int hourFormatted;
                        if (selectedHour >= 12) {
                            amPm = "PM";
                            hourFormatted = (selectedHour > 12) ? selectedHour - 12 : 12;
                        } else {
                            amPm = "AM";
                            hourFormatted = (selectedHour == 0) ? 12 : selectedHour;
                        }

                        String formattedTime = String.format(Locale.getDefault(), "%02d:%02d %s", hourFormatted, selectedMinute, amPm);
                        timeTextView.setText(formattedTime);

                    } catch (ParseException e) {
                        e.printStackTrace();
                        Toast.makeText(Plan_Eide_Png.this, "Invalid date format", Toast.LENGTH_SHORT).show();
                    }
                },
                hour,
                minute,
                false
        );

        timePickerDialog.show();
    }



    public void getCurrentLocationLatLng(Context context) {
        // Get location manager system service
        LocationManager locationManager = (LocationManager) context.getSystemService(Context.LOCATION_SERVICE);
        Location location = null;

        // Check for permissions
        if (ActivityCompat.checkSelfPermission(context, android.Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED &&
                ActivityCompat.checkSelfPermission(context, Manifest.permission.ACCESS_COARSE_LOCATION) != PackageManager.PERMISSION_GRANTED) {
            // Handle permission request if needed
            return;
        }

        // Get last known location from the location manager
        location = locationManager.getLastKnownLocation(LocationManager.GPS_PROVIDER);

        if (location != null) {
            // Get latitude and longitude
            double latitude = location.getLatitude();
            double longitude = location.getLongitude();

            // Convert it to string in required format
            get_current_location = latitude + "," + longitude;

            Log.d("CurrentLocation", "Location: " + get_current_location);
        } else {
            // Handle the case when location is not available
            Log.d("CurrentLocation", "Unable to get current location");
        }
    }
    void callapies(String get_mobile, String billll, String get_name){

        plan_ride_progress_bar.setVisibility(VISIBLE);
        scl_my_rout.setVisibility(GONE);
        RequestQueue requestQueue1= Volley.newRequestQueue(getApplicationContext());
        StringRequest stringRequest1=new StringRequest(com.android.volley.Request.Method.POST, Veriables.url + "insertUpdate", new com.android.volley.Response.Listener<String>() {
            @Override
            public void onResponse(String response) {
                try {
                    JSONObject jsonObject2=new JSONObject(response);

                    Log.d("get_status_apieshahakjvuhy",response);

                    String get_sts=jsonObject2.getString("status");
                    if (get_sts.equals("200")){

                        Toast.makeText(Plan_Eide_Png.this, "Booking added successfully", Toast.LENGTH_SHORT).show();
                        onBackPressed();
                        plan_ride_progress_bar.setVisibility(GONE);
                        scl_my_rout.setVisibility(VISIBLE);
                    }else {
                        plan_ride_progress_bar.setVisibility(GONE);
                        scl_my_rout.setVisibility(VISIBLE);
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
                params.put("km",distanceText+" km");
                params.put("date",getdate);
                params.put("time",formattedTime);
                params.put("userId",userId);
                params.put("vehicleType",get_cartyp);
                params.put("bookingId",get_random_number);
                params.put("tableName","booking");
                params.put("bookingStatus","0");
                params.put("startTripOtp",randomSixDigitNumber);
                params.put("price",billll);
                params.put("act","add");
                params.put("userNumber",get_mobile);
                params.put("userName",get_name);
                params.put("adminPercent",get_admin_percent);
                params.put("pricePerKm",km_price);
                params.put("extraKmPrice",extraPrice);
                return params;
            }
        };requestQueue1.add(stringRequest1);

    }

    public String generateRandomString() {
        String letters = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz";
        String digits = "0123456789";

        Random random = new Random();
        StringBuilder result = new StringBuilder();

        // Add 5 random letters
        for (int i = 0; i < 5; i++) {
            result.append(letters.charAt(random.nextInt(letters.length())));
        }

        // Add 7 random digits
        for (int i = 0; i < 7; i++) {
            result.append(digits.charAt(random.nextInt(digits.length())));
        }

        // Shuffle the combined string
        List<Character> characters = new ArrayList<>();
        for (char c : result.toString().toCharArray()) {
            characters.add(c);
        }
        Collections.shuffle(characters);

        StringBuilder finalString = new StringBuilder();
        for (char c : characters) {
            finalString.append(c);
        }
        return finalString.toString();
    }

    private void showVehicleTypePopup() {
        LayoutInflater inflater = (LayoutInflater) getSystemService(LAYOUT_INFLATER_SERVICE);
        View popupView = inflater.inflate(R.layout.layout_vehicle_type, null);

        RecyclerView recyclerView = popupView.findViewById(R.id.cycle_vehicle_type);
        TextView select_text = popupView.findViewById(R.id.select_text);
        select_text.setText("Select Vehicle Type");
        final PopupWindow popupWindow = new PopupWindow(
                popupView,
                RelativeLayout.LayoutParams.WRAP_CONTENT,
                RelativeLayout.LayoutParams.WRAP_CONTENT,
                true
        );
        int[] location = new int[2];
        dropdown_plan_ride.getLocationOnScreen(location);

        popupWindow.showAtLocation(dropdown_plan_ride, Gravity.NO_GRAVITY,
                location[0] + dropdown_plan_ride.getWidth(),
                location[1] + dropdown_plan_ride.getHeight());

        int passengerCount = 0;
        try {
            passengerCount = Integer.parseInt(etRate.getText().toString());
        } catch (NumberFormatException e) {
            passengerCount = 0;
        }

        RequestQueue requestQueue= Volley.newRequestQueue(getApplicationContext());
        int finalPassengerCount = passengerCount;
        StringRequest stringRequest=new StringRequest(com.android.volley.Request.Method.POST, Veriables.url + "routeCheck", new com.android.volley.Response.Listener<String>() {
            @Override
            public void onResponse(String response) {

                try {
                    JSONObject jsonObject=new JSONObject(response);

                    Log.d("check_vehical_type",response);

                    String get_sts=jsonObject.getString("status");
                    if (get_sts.equals("200")){
                        arrayList=new ArrayList<>();
                        JSONArray vehicleArray = jsonObject.getJSONArray("vehicleData");
                        for (int i = 0; i < vehicleArray.length(); i++) {
                            JSONObject vehicleObj = vehicleArray.getJSONObject(i);
                            String get_name = vehicleObj.getString("name");
                            String get_id = vehicleObj.getString("id");
                            String noOfPassenger = vehicleObj.getString("noOfPassenger");
                            Model_Vehicle_Type mdl=new Model_Vehicle_Type();

                            mdl.setText(get_name);
                            mdl.setId(get_id);
                            mdl.setNopas(noOfPassenger);
                            arrayList.add(mdl);
                        }
                        recyclerView.setLayoutManager(new LinearLayoutManager(getApplicationContext(), RecyclerView.VERTICAL,false));
                        Adaptor_Vehicle_Type adp=new Adaptor_Vehicle_Type(arrayList, getApplicationContext(), new Adaptor_Vehicle_Type.OnItemClickListener() {
                            @Override
                            public void onItemClick(String id, String text, String nopas) {
                                int selectedCapacity = Integer.parseInt(nopas); // vehicle capacity
                                if (finalPassengerCount > selectedCapacity) {
                                    Toast.makeText(getApplicationContext(),
                                            "Your passenger count is more than vehicle capacity!",
                                            Toast.LENGTH_SHORT).show();
                                } else {
                                    car_type_text.setText(text);
                                    car_type_id = id;
                                    popupWindow.dismiss();
                                }
                            }
                        });
                        recyclerView.setAdapter(adp);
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
                params.put("from",fromDistrictName );
                params.put("to",toDistrictName );
                params.put("fromState",fromStateName );
                params.put("toState",toStateName );
                params.put("vehicleType",car_type_id );
                return params;
            }
        };requestQueue.add(stringRequest);


    }

}
