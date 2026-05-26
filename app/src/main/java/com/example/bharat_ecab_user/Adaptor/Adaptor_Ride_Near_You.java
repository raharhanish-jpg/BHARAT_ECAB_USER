package com.example.bharat_ecab_user.Adaptor;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.bharat_ecab_user.Model.Model_Ride_Near_You;
import com.example.bharat_ecab_user.R;

import java.util.ArrayList;
import java.util.Collections;

public class Adaptor_Ride_Near_You extends RecyclerView.Adapter<Adaptor_Ride_Near_You.holder> {

    ArrayList<Model_Ride_Near_You> arrayList;

    Context context;

    public Adaptor_Ride_Near_You(ArrayList<Model_Ride_Near_You> arrayList, Context context) {
        Collections.reverse(arrayList);
        this.arrayList = arrayList;
        this.context = context;
    }

    @NonNull
    @Override
    public Adaptor_Ride_Near_You.holder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        View view= LayoutInflater.from(context).inflate(R.layout.layout_near_you,parent,false);

        return new holder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull Adaptor_Ride_Near_You.holder holder, int position) {

        holder.text.setText(arrayList.get(position).getText());
        holder.text1.setText(arrayList.get(position).getText1());
        holder.text2.setText(arrayList.get(position).getText2());
        holder.text3.setText(arrayList.get(position).getText3());

    }

    @Override
    public int getItemCount() {
        return arrayList.size();
    }

    public class holder extends RecyclerView.ViewHolder {

        TextView text,text1,text2,text3;

        public holder(@NonNull View itemView) {
            super(itemView);

            text=itemView.findViewById(R.id.text_layout_ride_near_you);
            text1=itemView.findViewById(R.id.text1_layout_ride_near_you);
            text2=itemView.findViewById(R.id.text2_layout_ride_near_you);
            text3=itemView.findViewById(R.id.text3_layout_ride_near_you);

        }
    }
}
