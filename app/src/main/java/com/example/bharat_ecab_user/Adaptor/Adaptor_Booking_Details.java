package com.example.bharat_ecab_user.Adaptor;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;


import com.example.bharat_ecab_user.Model.Model_Booking_Details;
import com.example.bharat_ecab_user.R;

import java.util.ArrayList;

public class Adaptor_Booking_Details extends RecyclerView.Adapter<Adaptor_Booking_Details.holder> {

    ArrayList<Model_Booking_Details> arrayList;

    Context context;

    int selectedPosition = 0;


    OnHomeItemClickListener listener;

    public Adaptor_Booking_Details(ArrayList<Model_Booking_Details> arrayList, Context context, OnHomeItemClickListener listener) {
        this.arrayList = arrayList;
        this.context = context;
        this.listener = listener;
    }

    @NonNull
    @Override
    public Adaptor_Booking_Details.holder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        View view= LayoutInflater.from(context).inflate(R.layout.layout_booking_details,parent,false);

        return new holder(view);
    }


    @Override
    public void onBindViewHolder(@NonNull Adaptor_Booking_Details.holder holder, @SuppressLint("RecyclerView") int position) {

        String currentText = arrayList.get(position).getText();
        holder.text_layout_home.setText(currentText);

        if (position == selectedPosition) {
            holder.text_layout_home.setBackgroundResource(R.drawable.text_background);
            holder.text_layout_home.setTextColor(ContextCompat.getColor(context, R.color.white));
        } else {
            holder.text_layout_home.setBackgroundResource(0);

            holder.text_layout_home.setTextColor(ContextCompat.getColor(context, R.color.black));
        }

        holder.itemView.setOnClickListener(v -> {
            if (selectedPosition != position) {
                selectedPosition = position;
                notifyDataSetChanged();
                listener.onHomeItemClick(position, currentText);
            }
        });
    }
    @Override
    public int getItemCount() {
        return arrayList.size();
    }

    public class holder extends RecyclerView.ViewHolder {

        TextView text_layout_home;

        public holder(@NonNull View itemView) {
            super(itemView);

            text_layout_home=itemView.findViewById(R.id.text_layout_home);

        }
    }

    public interface OnHomeItemClickListener {
        void onHomeItemClick(int position, String text);
    }

}
