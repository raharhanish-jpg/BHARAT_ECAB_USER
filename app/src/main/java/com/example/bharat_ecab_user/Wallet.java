package com.example.bharat_ecab_user;

import android.annotation.SuppressLint;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.android.volley.RequestQueue;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;
import com.example.bharat_ecab_user.Adaptor.Adaptor_Wallet;
import com.example.bharat_ecab_user.Model.Model_Wallet;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class Wallet extends AppCompatActivity {

    TextView price_wallet;

    ImageView back_press;

    RecyclerView cycle_wallet;

    String get_data;

    ArrayList<Model_Wallet> arrayList;

    String userId;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_wallet);
        price_wallet=findViewById(R.id.price_wallet);
        back_press=findViewById(R.id.back_press);
        back_press.setOnClickListener(v->onBackPressed());
        cycle_wallet=findViewById(R.id.cycle_wallet);
        get_data=getIntent().getStringExtra("value");
        price_wallet.setText("₹"+get_data);
        SharedPreferences sharedPreferences = getSharedPreferences("UserPrefs", MODE_PRIVATE);
        userId = sharedPreferences.getString("userId",null);
        setCycle_wallet();
    }
    void setCycle_wallet(){
        RequestQueue requestQueue = Volley.newRequestQueue(getApplicationContext());
        StringRequest stringRequest = new StringRequest(com.android.volley.Request.Method.POST, Veriables.url + "getTableData",
                new com.android.volley.Response.Listener<String>() {
                    @Override
                    public void onResponse(String response) {
                        try {
                            JSONObject jsonObject = new JSONObject(response);
                            String get_sts = jsonObject.getString("status");
                            if (get_sts.equals("200")) {
                                arrayList=new ArrayList<>();
                                String get_msz = jsonObject.getString("message");
                                JSONArray jsonArray = new JSONArray(get_msz);
                                for (int vl = 0; vl < jsonArray.length(); vl++) {
                                    JSONObject jsonObject1 = jsonArray.getJSONObject(vl);
                                    String detail = jsonObject1.getString("detail");
                                    String createdAt = jsonObject1.getString("createdAt");
                                    String type = jsonObject1.getString("type");
                                    String amount = jsonObject1.getString("amount");
                                    Model_Wallet mdl=new Model_Wallet();
                                    mdl.setText(type);
                                    mdl.setText1(createdAt);
                                    mdl.setText2(detail);
                                    mdl.setAmount(amount);
                                    arrayList.add(mdl);
                                }
                                cycle_wallet.setLayoutManager(new LinearLayoutManager(getApplicationContext(),RecyclerView.VERTICAL,false));
                                Adaptor_Wallet adp=new Adaptor_Wallet(arrayList,getApplicationContext());
                                cycle_wallet.setAdapter(adp);
                            }
                        } catch (JSONException e) {
                            e.printStackTrace();
                        }
                    }
                }, new com.android.volley.Response.ErrorListener() {
            @Override
            public void onErrorResponse(VolleyError error) {
                error.printStackTrace();
            }
        }) {
            @Nullable
            @Override
            protected Map<String, String> getParams() {
                Map<String, String> params = new HashMap<>();
                params.put("userId", userId);
                params.put("tableName", "userPassbook");
                return params;
            }
        };
        requestQueue.add(stringRequest);
    }
}