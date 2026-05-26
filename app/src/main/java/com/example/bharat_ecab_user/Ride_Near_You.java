package com.example.bharat_ecab_user;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.example.bharat_ecab_user.Adaptor.Adaptor_Ride_Near_You;
import com.example.bharat_ecab_user.Model.Model_Ride_Near_You;

import java.util.ArrayList;

public class Ride_Near_You extends AppCompatActivity {

    RecyclerView cycle_ride_near_you;
    ImageView back_press;
    LinearLayout car_type_ride_near_you,luggage_carrear_ride_near_you;
    ArrayList<Model_Ride_Near_You> arrayList;

    PopupWindow mainPopupWindow;
    PopupWindow nestedPopupWindow;
    private boolean isNestedVisible = false;

    RelativeLayout relative_ride_near_you;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_ride_near_you);

        cycle_ride_near_you = findViewById(R.id.cycle_ride_near_you);
        back_press = findViewById(R.id.back_press);
        car_type_ride_near_you = findViewById(R.id.car_type_ride_near_you);
        relative_ride_near_you = findViewById(R.id.relative_ride_near_you);
        luggage_carrear_ride_near_you = findViewById(R.id.luggage_carrear_ride_near_you);

        back_press.setOnClickListener(v -> onBackPressed());

//        car_type_ride_near_you.setOnClickListener(v -> showPopup());

        luggage_carrear_ride_near_you.setOnClickListener(v -> showLuggagePopup(v));


        setCycle_ride_near_you();
    }
    @SuppressLint("MissingInflatedId")
//    private void showPopup() {
//        View popupView = LayoutInflater.from(this).inflate(R.layout.popup_ride_near_you, null);
//
//        mainPopupWindow = new PopupWindow(popupView,
//                ViewGroup.LayoutParams.WRAP_CONTENT,
//                ViewGroup.LayoutParams.WRAP_CONTENT,
//                true);
//
//        relative_ride_near_you.setAlpha(0.3f);
//
//        // Dismiss listener to restore background and close nested popup
//        mainPopupWindow.setOnDismissListener(() -> {
//            relative_ride_near_you.setAlpha(1.0f);
//            if (nestedPopupWindow != null && nestedPopupWindow.isShowing()) {
//                nestedPopupWindow.dismiss();
//            }
//        });
//
//        int[] location = new int[2];
//        car_type_ride_near_you.getLocationOnScreen(location);
//
//        float scale = getResources().getDisplayMetrics().density;
//        int marginTop = (int) (10 * scale + 0.5f);
//
//        mainPopupWindow.showAtLocation(car_type_ride_near_you, Gravity.TOP | Gravity.START,
//                location[0], location[1] + car_type_ride_near_you.getHeight() + marginTop);
//
//        // Main options
//        TextView option1 = popupView.findViewById(R.id.option1);
//        TextView option2 = popupView.findViewById(R.id.option2);
//        LinearLayout optionTraveller = popupView.findViewById(R.id.option5);
//
//        option1.setOnClickListener(v -> mainPopupWindow.dismiss());
//        option2.setOnClickListener(v -> mainPopupWindow.dismiss());
//
//        // Show nested popup on Traveller click
//        optionTraveller.setOnClickListener(v -> showNestedPopup(v));
//    }
//
//    private void showNestedPopup(View anchorView) {
//        View nestedView = LayoutInflater.from(this).inflate(R.layout.popup_nested_seater, null);
//
//        nestedPopupWindow = new PopupWindow(nestedView,
//                ViewGroup.LayoutParams.WRAP_CONTENT,
//                ViewGroup.LayoutParams.WRAP_CONTENT,
//                true);
//
//        nestedPopupWindow.showAsDropDown(anchorView, 0, 0); // or custom position
//
//        // Optional: dismiss main on nested click
//        TextView seater12 = nestedView.findViewById(R.id.option12);
//        seater12.setOnClickListener(v -> {
//            nestedPopupWindow.dismiss();
//            mainPopupWindow.dismiss();
//        });
//    }

    private void showLuggagePopup(View anchorView) {
        View popupView = LayoutInflater.from(this).inflate(R.layout.popup_yes_no, null);

        PopupWindow popupWindow = new PopupWindow(popupView,
                ViewGroup.LayoutParams.WRAP_CONTENT,
                ViewGroup.LayoutParams.WRAP_CONTENT,
                true);

        // Set background alpha
        relative_ride_near_you.setAlpha(0.3f);

        // Reset background when popup dismisses
        popupWindow.setOnDismissListener(() -> relative_ride_near_you.setAlpha(1.0f));

        popupWindow.showAsDropDown(anchorView, 0, 0);

        TextView yesOption = popupView.findViewById(R.id.yes_option);
        TextView noOption = popupView.findViewById(R.id.no_option);

        yesOption.setOnClickListener(v -> {
            popupWindow.dismiss();
            // Add your action for "Yes"
        });

        noOption.setOnClickListener(v -> {
            popupWindow.dismiss();
            // Add your action for "No"
        });
    }


    void setCycle_ride_near_you(){

        cycle_ride_near_you.setLayoutManager(new LinearLayoutManager(getApplicationContext(),RecyclerView.VERTICAL,false));
        arrayList=new ArrayList<>();
        arrayList.add(new Model_Ride_Near_You("SUV","Capacity-4","7:38 PM, 6 mins away","Rs. 500.12"));
        arrayList.add(new Model_Ride_Near_You("SUV","Capacity-4","7:38 PM, 6 mins away","Rs. 500.12"));
        arrayList.add(new Model_Ride_Near_You("SUV","Capacity-4","7:38 PM, 6 mins away","Rs. 500.12"));
        arrayList.add(new Model_Ride_Near_You("SUV","Capacity-4","7:38 PM, 6 mins away","Rs. 500.12"));
        arrayList.add(new Model_Ride_Near_You("SUV","Capacity-4","7:38 PM, 6 mins away","Rs. 500.12"));
        arrayList.add(new Model_Ride_Near_You("SUV","Capacity-4","7:38 PM, 6 mins away","Rs. 500.12"));
        Adaptor_Ride_Near_You adp=new Adaptor_Ride_Near_You(arrayList,getApplicationContext());
        cycle_ride_near_you.setAdapter(adp);

    }





}