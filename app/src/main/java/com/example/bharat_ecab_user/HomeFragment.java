package com.example.bharat_ecab_user;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.location.Address;
import android.location.Geocoder;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Bundle;

import androidx.annotation.Nullable;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.widget.Toolbar;
import androidx.core.content.ContextCompat;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;

import android.os.Looper;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.AutoCompleteTextView;
import android.widget.EditText;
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
import com.example.bharat_ecab_user.Adaptor.Adaptor_Home_Fragment;
import com.example.bharat_ecab_user.Adaptor.Adaptor_Home_Fragment1;
import com.example.bharat_ecab_user.Model.Model_Home_Fragment;
import com.example.bharat_ecab_user.Model.Model_Home_Fragment1;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.libraries.places.api.Places;
import com.google.android.libraries.places.api.model.AutocompletePrediction;
import com.google.android.libraries.places.api.model.Place;
import com.google.android.libraries.places.api.model.RectangularBounds;
import com.google.android.libraries.places.api.net.FetchPlaceRequest;
import com.google.android.libraries.places.api.net.FindAutocompletePredictionsRequest;
import com.google.android.libraries.places.api.net.PlacesClient;
import com.google.android.material.navigation.NavigationView;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;


public class HomeFragment extends Fragment {

    RecyclerView cycle_home_fragment, cycle_home_fragment1;

    NavigationView nevigation;

    DrawerLayout drawer;

    String get_name;

    String get_mobile;

    String get_mobile1;
    String get_name1;
    String latLong;

    Toolbar tlbareee;
    ArrayList<Model_Home_Fragment> arrayList;

    private LocationManager locationManager;

    TextView user_name,contact,no_booking_text,btnRide_home_fragment;

    ImageView image_home_fragment,clearTextIcon,clear_text_icon1;

    private static final int LOCATION_PERMISSION_REQUEST_CODE = 100;

    String driverPercent;

    String get_text_enter_drop_location;

    String get_drop_location_user = "";
    String get_drop_location_user1 = "";

    String dropAddress = "";

    String pickAddress = "";
    ArrayList<Model_Home_Fragment1> arrayList1;

    String userId;
    String get_wallet;

    private String fullAddress = "";

    private AutoCompleteTextView enter_drop_location,get_live_location;
    private PlacesClient placesClient;
    private LatLng dropLatLng;

    SwipeRefreshLayout swipeRefresh;


    @SuppressLint("MissingInflatedId")
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View view = inflater.inflate(R.layout.fragment_home, container, false);

        swipeRefresh = view.findViewById(R.id.swipeRefresh);
        cycle_home_fragment = view.findViewById(R.id.cycle_home_fragment);
        nevigation = view.findViewById(R.id.nevigation);
        enter_drop_location = view.findViewById(R.id.enter_drop_location);
        get_live_location = view.findViewById(R.id.get_liveee_location);
        image_home_fragment = view.findViewById(R.id.image_home_fragment);
        no_booking_text = view.findViewById(R.id.no_booking_text);
        btnRide_home_fragment = view.findViewById(R.id.btnRide_home_fragment);
        cycle_home_fragment1 = view.findViewById(R.id.cycle_home_fragment1);
        clear_text_icon1 = view.findViewById(R.id.clear_text_icon1);
        tlbareee = view.findViewById(R.id.tlbareee);
        clearTextIcon = view.findViewById(R.id.clear_text_icon);
        drawer = view.findViewById(R.id.drawer);
        SharedPreferences sharedPreferences = getActivity().getSharedPreferences("UserPrefs", Context.MODE_PRIVATE);
        userId = sharedPreferences.getString("userId", null);
        SharedPreferences prefs = getActivity().getSharedPreferences("MyPrefs", Context.MODE_PRIVATE);
        latLong = prefs.getString("latlong", null);
        ActionBarDrawerToggle tgl = new ActionBarDrawerToggle(getActivity(), drawer, tlbareee, R.string.open, R.string.close);
        tgl.getDrawerArrowDrawable().setColor(getResources().getColor(R.color.black));
        tgl.syncState();
        btnRide_home_fragment.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(getContext(), Plan_Eide_Png.class));
            }
        });
        if (latLong != null) {
            // 2. Split latLong into latitude and longitude
            String[] latLngArray = latLong.split(",");
            if (latLngArray.length == 2) {
                double latitude = Double.parseDouble(latLngArray[0]);
                double longitude = Double.parseDouble(latLngArray[1]);

                // 3. Use Geocoder to get address
                Geocoder geocoder = new Geocoder(getContext(), Locale.getDefault());
                try {
                    List<Address> addresses = geocoder.getFromLocation(latitude, longitude, 1);
                    if (addresses != null && !addresses.isEmpty()) {
                        Address addressObj = addresses.get(0);
                        fullAddress = addressObj.getAddressLine(0);

                        get_live_location.setText(fullAddress);
                        getDropLocationFromText1(fullAddress);
                    } else {
                        fullAddress = "Unable to get address";
                    }
                } catch (IOException e) {
                    e.printStackTrace();
                    fullAddress = "Error fetching address";
                }

                // 4. Toast for confirmation

            }
        }

        if (!Places.isInitialized()) {
            Places.initialize(requireContext().getApplicationContext(), "AIzaSyBVMVyYOuV4L_B6DvxIkDmCJxvwUFPvZQg");
        }
        placesClient = Places.createClient(requireContext());
        setupAutoCompleteInFragment(get_live_location);
        setupAutoCompleteInFragment(enter_drop_location);


        drawer.addDrawerListener(new DrawerLayout.DrawerListener() {
            @Override
            public void onDrawerSlide(View drawerView, float slideOffset) {
            }

            @Override
            public void onDrawerOpened(View drawerView) {
                ((Home_Png)getActivity()).setBottomNavVisibility(false);
            }

            @Override
            public void onDrawerClosed(View drawerView) {
                ((Home_Png)getActivity()).setBottomNavVisibility(true);
            }

            @Override
            public void onDrawerStateChanged(int newState) {
            }
        });




        enter_drop_location.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
                // Not needed in most cases
            }
            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {

            }

            @Override
            public void afterTextChanged(Editable s) {
                String query = s.toString().trim();
                get_text_enter_drop_location = enter_drop_location.getText().toString();

                if (!query.isEmpty()) {
                    if (!query.isEmpty()) {
                        get_km(get_text_enter_drop_location);
                    }

                }

                if (s.toString().trim().isEmpty()) {
                    cycle_home_fragment.setVisibility(View.VISIBLE);
                    image_home_fragment.setVisibility(View.VISIBLE);
                    cycle_home_fragment1.setVisibility(View.GONE);
                    clear_text_icon1.setVisibility(View.GONE);
                    if (btnRide_home_fragment.getVisibility() == View.VISIBLE) {
                        btnRide_home_fragment.setVisibility(View.GONE);
                    }
                    if (no_booking_text.getVisibility() == View.VISIBLE) {
                        no_booking_text.setVisibility(View.GONE);
                    }
                    return;
                } else {
                    cycle_home_fragment.setVisibility(View.GONE);
                    image_home_fragment.setVisibility(View.GONE);
                    cycle_home_fragment1.setVisibility(View.VISIBLE);
                    clear_text_icon1.setVisibility(View.VISIBLE);
                    btnRide_home_fragment.setVisibility(View.GONE);
                    no_booking_text.setVisibility(View.GONE);
                }


                getDropLocationFromText(s.toString());
            }
        });

        clear_text_icon1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                enter_drop_location.setText("");
            }
        });
        get_live_location.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {

            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {

            }

            @Override
            public void afterTextChanged(Editable s) {

                if (s.length() > 0) {
                    clearTextIcon.setVisibility(View.VISIBLE);
                } else {
                    clearTextIcon.setVisibility(View.GONE);
                }

                getDropLocationFromText1(s.toString());
            }
        });

        clearTextIcon.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                get_live_location.setText("");
            }
        });

        swipeRefresh.setOnRefreshListener(new SwipeRefreshLayout.OnRefreshListener() {
            @Override
            public void onRefresh() {
                // Yaha apna refresh ka code likh
                // jaise API call wapis marna hai ya data reload karna hai

                drawer.addDrawerListener(tgl);
                setCycle_home_fragment();


//        get_km(get_text_enter_drop_location);
                get_user_data();
                setNevigation();
                // Refresh complete hone ke baad indicator hide karna
                swipeRefresh.setRefreshing(false);
            }
        });

        drawer.addDrawerListener(tgl);
        setCycle_home_fragment();


//        get_km(get_text_enter_drop_location);
        get_user_data();
        setNevigation();

        return view;
    }

    void get_user_data(){
        RequestQueue requestQueue2 = Volley.newRequestQueue(getContext());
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
                            get_mobile1 = jsonObject1.optString("mobile", "-");
                            get_name1   = jsonObject1.optString("name", "-");
                            get_wallet  = jsonObject1.optString("wallet", "-");


                            // Safe UI updat
                        }
                        contact.setText("+91 " + get_mobile1);
                        user_name.setText(get_name1);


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

    private void setupAutoCompleteInFragment(AutoCompleteTextView autoTextView) {
        autoTextView.setThreshold(1);

        autoTextView.addTextChangedListener(new TextWatcher() {
            @Override public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            @Override public void afterTextChanged(Editable s) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                if (!s.toString().isEmpty()) {
                    // Bounds for India
                    RectangularBounds bounds = RectangularBounds.newInstance(
                            new LatLng(6.5546079, 68.1113787),     // Southwest India
                            new LatLng(35.6745457, 97.395561)      // Northeast India
                    );

                    FindAutocompletePredictionsRequest request = FindAutocompletePredictionsRequest.builder()
                            .setCountries("IN") // Show only Indian results
                            .setLocationBias(bounds)
                            .setQuery(s.toString())
                            .build();

                    placesClient.findAutocompletePredictions(request)
                            .addOnSuccessListener(response -> {
                                List<String> suggestions = new ArrayList<>();
                                for (AutocompletePrediction prediction : response.getAutocompletePredictions()) {
                                    suggestions.add(prediction.getFullText(null).toString());
                                }

                                ArrayAdapter<String> adapter = new ArrayAdapter<>(requireContext(),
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
                    .setCountries("IN") // Add here too just in case
                    .build();

            placesClient.findAutocompletePredictions(request)
                    .addOnSuccessListener(response -> {
                        if (!response.getAutocompletePredictions().isEmpty()) {
                            String placeId = response.getAutocompletePredictions().get(0).getPlaceId();
                            FetchPlaceRequest placeRequest = FetchPlaceRequest.builder(placeId, List.of(Place.Field.LAT_LNG)).build();

                            placesClient.fetchPlace(placeRequest)
                                    .addOnSuccessListener(fetchPlaceResponse -> {
                                        dropLatLng = fetchPlaceResponse.getPlace().getLatLng();
                                        Toast.makeText(requireContext(), "Drop Point Set!", Toast.LENGTH_SHORT).show();
                                    });
                        }
                    });
        });
    }




    void setCycle_home_fragment(){

        cycle_home_fragment.setLayoutManager(new LinearLayoutManager(getContext(),RecyclerView.VERTICAL,false));
        arrayList=new ArrayList<>();
        arrayList.add(new Model_Home_Fragment("Amit University","42, block B, ADA colony, Alligarh (UP)"));
        arrayList.add(new Model_Home_Fragment("Metro Station","Bhadurgarh City, Jhajjar (HR)"));
        Adaptor_Home_Fragment adp=new Adaptor_Home_Fragment(arrayList,getContext());
        cycle_home_fragment.setAdapter(adp);

    }
    void setNevigation(){

        View headerView = nevigation.getHeaderView(0);

        LinearLayout booking_details = headerView.findViewById(R.id.booking_details);
        LinearLayout wallet = headerView.findViewById(R.id.wallet);
        LinearLayout logout_btn = headerView.findViewById(R.id.logout_btn);
        LinearLayout terms_conditionssss = headerView.findViewById(R.id.terms_conditionssss);
        LinearLayout privacy = headerView.findViewById(R.id.privacy);
        LinearLayout cancilation = headerView.findViewById(R.id.cancilation);
        user_name = headerView.findViewById(R.id.user_name);
        contact = headerView.findViewById(R.id.contact);

        booking_details.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(getContext(), Booking_Detaills_Png.class));
                drawer.close();
            }
        });
        terms_conditionssss.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent=new Intent(getContext(), Terms.class);
                intent.putExtra("value","Terms");
                startActivity(intent);
            }
        });
        cancilation.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent=new Intent(getContext(), Terms.class);
                intent.putExtra("value","Cancel");
                startActivity(intent);
            }
        });
        privacy.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent=new Intent(getContext(), Terms.class);
                intent.putExtra("value","Privacy");
                startActivity(intent);
            }
        });

        wallet.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent=new Intent(getContext(), Wallet.class);
                intent.putExtra("value",get_wallet);
                startActivity(intent);
                drawer.close();
            }
        });


        logout_btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                drawer.close();
                AlertDialog.Builder builder = new AlertDialog.Builder(requireContext());

                builder.setTitle("Are you sure you want to logout?");
                builder.setCancelable(false);

                builder.setPositiveButton("Logout", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        // Yaha logout ka code dalega
                        SharedPreferences sharedPreferences = requireActivity().getSharedPreferences("UserPrefs", Context.MODE_PRIVATE);
                        SharedPreferences.Editor editor = sharedPreferences.edit();
                        editor.clear();
                        editor.apply();

                        startActivity(new Intent(requireActivity(), Register_SignUp_png.class));
                        requireActivity().finish();
                    }
                });

                builder.setNegativeButton("Cancel", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        dialog.dismiss(); // dismiss dialog
                    }
                });

                builder.show();
            }
        });



    }
    void get_km(String get_text_enter_drop_location) {

        Context context = getContext();
        if (context == null) return;

        RequestQueue requestQueue = Volley.newRequestQueue(context);

        StringRequest stringRequest = new StringRequest(Request.Method.POST, Veriables.url + "getTableData", new Response.Listener<String>() {
            @Override
            public void onResponse(String response) {
                try {
                    JSONObject jsonObject = new JSONObject(response);
                    String get_sts = jsonObject.getString("status");
                    Log.d("get_km_response_1", response);

                    if (get_sts.equals("200")) {
                        String get_msz = jsonObject.getString("message");

                        JSONArray jsonArray = new JSONArray(get_msz);
                        for (int vl = 0; vl < jsonArray.length(); vl++) {
                            JSONObject jsonObject1 = jsonArray.getJSONObject(vl);
                            driverPercent = jsonObject1.getString("adminPercent");
                        }
                        Context activityContext = getActivity();
                        if (activityContext == null) return;

                        RequestQueue requestQueue2 = Volley.newRequestQueue(activityContext);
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
                                            get_mobile = jsonObject1.getString("mobile");
                                            get_name = jsonObject1.getString("name");

                                        }

                                        get_driver(driverPercent, get_text_enter_drop_location, get_mobile, get_name, String.valueOf(get_live_location));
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
                params.put("tableName", "admin");
                return params;
            }
        };

        requestQueue.add(stringRequest);
    }


    void get_driver(String percent, String get_text_enter_drop_location, String get_mobile, String get_name, String get_live_location) {
        Context context = getContext();
        if (context == null) return;

        RequestQueue requestQueue = Volley.newRequestQueue(context);
        StringRequest stringRequest = new StringRequest(Request.Method.POST, Veriables.url + "getTableData",
                new Response.Listener<String>() {
                    @Override
                    public void onResponse(String response) {
                        try {
                            JSONObject jsonObject = new JSONObject(response);
                            String get_sts = jsonObject.getString("status");
                            Log.d("", response);

                            if (get_sts.equals("200")) {
                                arrayList1 = new ArrayList<>();

                                String get_msz = jsonObject.getString("message");
                                JSONArray jsonArray = new JSONArray(get_msz);

                                for (int vl = 0; vl < jsonArray.length(); vl++) {
                                    JSONObject jsonObject1 = jsonArray.getJSONObject(vl);
                                    String status = jsonObject1.getString("status");


                                    String pickDateForData = jsonObject1.getString("pickDate");
                                    String pickTimeForData = jsonObject1.getString("PickTime");

                                    if (status.equals("0")) {
                                        String fullDateTime = pickDateForData + " " + pickTimeForData;  // "09-07-2025 03:30 PM"
                                        SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy hh:mm a", Locale.getDefault());
                                        try {
                                            Date dataDateTime = sdf.parse(fullDateTime);
                                            Date currentDateTime = new Date();

                                            if (dataDateTime != null && dataDateTime.after(currentDateTime)) {
                                                // sirf future ka time hoga toh yeh block chalega
                                                // yaha tumhara data add krne ka code aayega

                                                String pickFrom = jsonObject1.getString("pickFrom");
                                                String dropTo = jsonObject1.getString("dropTo");
                                                String driverId = jsonObject1.getString("driverId");
                                                String vehicleNo = jsonObject1.getString("vehicleNo");
                                                String pickDate = jsonObject1.getString("pickDate");
                                                String PickTime = jsonObject1.getString("PickTime");
                                                String rate = jsonObject1.getString("rate");
                                                String driverName = jsonObject1.getString("driverName");
                                                String distance = jsonObject1.getString("distance");
                                                String bookingId = jsonObject1.getString("bookingId");
                                                String carType = jsonObject1.getString("carType");
                                                String driverNumber = jsonObject1.getString("driverNumber");
                                                String get_id_driver_bok = jsonObject1.getString("id");
                                                String extraKmPrice = jsonObject1.getString("extraKmPrice");

                                                double rateValue = Double.parseDouble(rate);
                                                double percentValue = Double.parseDouble(percent);
                                                double increasedRate = rateValue + (rateValue * percentValue / 100);
                                                String increasedRateString = String.format("%.2f", increasedRate);

                                                // Driver pickup & drop lat/lng
                                                String[] pickLatLng = pickFrom.split(",");
                                                double pickLat = Double.parseDouble(pickLatLng[0]);
                                                double pickLng = Double.parseDouble(pickLatLng[1]);

                                                String[] dropLatLng = dropTo.split(",");
                                                double dropLat = Double.parseDouble(dropLatLng[0]);
                                                double dropLng = Double.parseDouble(dropLatLng[1]);

                                                // User pickup lat/lng
                                                double userPickLat = 0.0, userPickLng = 0.0;
                                                if (get_drop_location_user1 != null && get_drop_location_user1.contains(",")) {
                                                    String[] userPick = get_drop_location_user1.split(",");
                                                    userPickLat = Double.parseDouble(userPick[0]);
                                                    userPickLng = Double.parseDouble(userPick[1]);
                                                } else if (latLong != null && latLong.contains(",")) {
                                                    String[] userPick = latLong.split(",");
                                                    userPickLat = Double.parseDouble(userPick[0]);
                                                    userPickLng = Double.parseDouble(userPick[1]);
                                                }

                                                // User drop lat/lng
                                                double userDropLat = 0.0, userDropLng = 0.0;
                                                if (get_drop_location_user != null && get_drop_location_user.contains(",")) {
                                                    String[] userDrop = get_drop_location_user.split(",");
                                                    userDropLat = Double.parseDouble(userDrop[0]);
                                                    userDropLng = Double.parseDouble(userDrop[1]);
                                                }

                                                // Distance calculations
                                                double pickupDistance = calculateHaversineDistance(pickLat, pickLng, userPickLat, userPickLng);
                                                double dropDistance = calculateHaversineDistance(dropLat, dropLng, userDropLat, userDropLng);
                                                double totalDistance = calculateHaversineDistance(pickLat, pickLng, userPickLat, userPickLng);
                                                String distanceText = String.format("%.2f km", totalDistance);
                                                double timeInMinutes = (totalDistance / 40) * 60;
                                                String timeText = String.format("%.0f min", timeInMinutes);

                                                // Final filter condition
                                                boolean shouldShowData = pickupDistance <= 20 && dropDistance <= 20;

                                                // Only show if both match
                                                if (shouldShowData) {
                                                    Geocoder geocoder = new Geocoder(getContext(), Locale.getDefault());
                                                    String pickAddress = "";
                                                    String dropAddress = "";

                                                    try {
                                                        List<Address> pickAddresses = geocoder.getFromLocation(pickLat, pickLng, 1);
                                                        if (pickAddresses != null && !pickAddresses.isEmpty()) {
                                                            pickAddress = pickAddresses.get(0).getAddressLine(0);
                                                        }

                                                        List<Address> dropAddresses = geocoder.getFromLocation(dropLat, dropLng, 1);
                                                        if (dropAddresses != null && !dropAddresses.isEmpty()) {
                                                            dropAddress = dropAddresses.get(0).getAddressLine(0);
                                                        }
                                                    } catch (IOException e) {
                                                        e.printStackTrace();
                                                    }

                                                    Model_Home_Fragment1 mdl = new Model_Home_Fragment1();
                                                    mdl.setText(bookingId);
                                                    mdl.setText1(carType);
                                                    mdl.setText2(pickFrom);
                                                    mdl.setText3(dropAddress);
                                                    mdl.setText4(pickDate);
                                                    mdl.setText5(PickTime);
                                                    mdl.setTextkm(distance);
                                                    mdl.setVcl_no(vehicleNo);
                                                    mdl.setExtraKmPrice(extraKmPrice);
                                                    mdl.setDriverid(driverId);
                                                    mdl.setUser_mobile(get_mobile);
                                                    mdl.setDriver_drop_location(dropTo);
                                                    mdl.setUser_name(get_name);
                                                    mdl.setUserId(userId);
                                                    mdl.setPrice_per_km("25");
                                                    mdl.setRate(rate);
                                                    mdl.setDriverNumber(driverNumber);
                                                    mdl.setId(get_id_driver_bok);
                                                    mdl.setAdmin_percent(percent);
                                                    mdl.setText_price(increasedRateString);
                                                    mdl.setDrop_location(get_drop_location_user);
                                                    mdl.setTime(timeText);
                                                    mdl.setPick_location(get_drop_location_user1);
                                                    mdl.setDriver_pick_location(latLong);
                                                    mdl.setDistance(distanceText);
                                                    mdl.setDriverName(driverName);
                                                    mdl.setWallet(get_wallet);
                                                    arrayList1.add(mdl);
                                                }
                                            }
                                        } catch (Exception e) {
                                            e.printStackTrace();
                                        }


                                    }
                                }

                                if (arrayList1.isEmpty()) {
                                    if (!enter_drop_location.getText().toString().trim().isEmpty()) {
                                        btnRide_home_fragment.setVisibility(View.VISIBLE);
                                        no_booking_text.setVisibility(View.VISIBLE);
                                    }
                                } else {
                                    btnRide_home_fragment.setVisibility(View.GONE);
                                    no_booking_text.setVisibility(View.GONE);
                                }


                                cycle_home_fragment1.setLayoutManager(new LinearLayoutManager(context, RecyclerView.VERTICAL, false));
                                Adaptor_Home_Fragment1 adp = new Adaptor_Home_Fragment1(arrayList1, context);
                                cycle_home_fragment1.setAdapter(adp);
                            }
                        } catch (JSONException e) {
                            e.printStackTrace();
                        }
                    }
                },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        // Handle error here
                    }
                }) {
            @Nullable
            @Override
            protected Map<String, String> getParams() {
                Map<String, String> params = new HashMap<>();
                params.put("tableName", "driverRoute");
                return params;
            }
        };

        requestQueue.add(stringRequest);
    }


    private void getDropLocationFromText(String userInput) {
        Geocoder geocoder = new Geocoder(getContext(), Locale.getDefault());

        if (!userInput.trim().isEmpty()) {
            try {
                List<Address> addresses = geocoder.getFromLocationName(userInput, 1);
                if (addresses != null && !addresses.isEmpty()) {
                    Address address = addresses.get(0);
                    double lat = address.getLatitude();
                    double lng = address.getLongitude();

                    // Update your string
                    get_drop_location_user = lat + "," + lng;

                    // Show Toast

                } else {
                    get_drop_location_user = "";
                    Toast.makeText(getContext(), "No address found", Toast.LENGTH_SHORT).show();
                }
            } catch (IOException e) {
                e.printStackTrace();
                Toast.makeText(getContext(), "Error finding address", Toast.LENGTH_SHORT).show();
            }
        } else {
            get_drop_location_user = "";
            // Optionally show a toast if you want:
            // Toast.makeText(getApplicationContext(), "No address found", Toast.LENGTH_SHORT).show();
        }

        // If needed, store this string somewhere accessible
        // e.g., as a class variable or SharedPreference
        // For now, we can just print/log:
        Log.d("DropLocation", "get_drop_location_user: " + get_drop_location_user);
    }


    private void getDropLocationFromText1(String userInput) {
        Geocoder geocoder = new Geocoder(getContext(), Locale.getDefault());

        if (!userInput.trim().isEmpty()) {
            try {
                List<Address> addresses = geocoder.getFromLocationName(userInput, 1);
                if (addresses != null && !addresses.isEmpty()) {
                    Address address = addresses.get(0);
                    double lat = address.getLatitude();
                    double lng = address.getLongitude();

                    // Update your string
                    get_drop_location_user1 = lat + "," + lng;

                    // Show Toast

                } else {
                    get_drop_location_user1 = "";
                    Toast.makeText(getContext(), "No address found", Toast.LENGTH_SHORT).show();
                }
            } catch (IOException e) {
                e.printStackTrace();
                Toast.makeText(getContext(), "Error finding address", Toast.LENGTH_SHORT).show();
            }
        } else {
            get_drop_location_user1 = "";
            // Optionally show a toast if you want:
            // Toast.makeText(getApplicationContext(), "No address found", Toast.LENGTH_SHORT).show();
        }

        // If needed, store this string somewhere accessible
        // e.g., as a class variable or SharedPreference
        // For now, we can just print/log:
        Log.d("DropLocation", "get_drop_location_user: " + get_drop_location_user);
    }

    private double calculateHaversineDistance(double lat1, double lon1, double lat2, double lon2) {
        final int R = 6371; // Radius of earth in KM
        double latDistance = Math.toRadians(lat2 - lat1);
        double lonDistance = Math.toRadians(lon2 - lon1);
        double a = Math.sin(latDistance / 2) * Math.sin(latDistance / 2)
                + Math.cos(Math.toRadians(lat1)) * Math.cos(Math.toRadians(lat2))
                * Math.sin(lonDistance / 2) * Math.sin(lonDistance / 2);
        double c = 2 * Math.atan2(Math.sqrt(a), Math.sqrt(1 - a));
        return R * c; // Distance in km
    }


}