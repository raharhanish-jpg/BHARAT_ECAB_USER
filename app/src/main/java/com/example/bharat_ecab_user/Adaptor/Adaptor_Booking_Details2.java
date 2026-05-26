package com.example.bharat_ecab_user.Adaptor;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.chaos.view.PinView;
import com.example.bharat_ecab_user.Model.Model_Booking_Details2;
import com.example.bharat_ecab_user.R;

import java.util.ArrayList;
import java.util.Collections;

public class Adaptor_Booking_Details2 extends RecyclerView.Adapter<Adaptor_Booking_Details2.holder> {

    ArrayList<Model_Booking_Details2> arrayList;

    Context context;

    public Adaptor_Booking_Details2(ArrayList<Model_Booking_Details2> arrayList, Context context) {
        this.arrayList = arrayList;
        this.context = context;

    }

    @NonNull
    @Override
    public Adaptor_Booking_Details2.holder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        View view= LayoutInflater.from(context).inflate(R.layout.layout_booking_details2,parent,false);

        return new holder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull Adaptor_Booking_Details2.holder holder, int position) {

        holder.text.setText(arrayList.get(position).getText());
        holder.text1.setText(arrayList.get(position).getText1());
        holder.text2.setText(arrayList.get(position).getText2());
        holder.text3.setText(arrayList.get(position).getText3());
        holder.text4.setText(arrayList.get(position).getText4());
        holder.text3.setCursorVisible(false);        // Cursor hide
        holder.text3.setFocusable(false);            // Disable focus
        holder.text3.setFocusableInTouchMode(false); // No touch interaction
        holder.text3.setLongClickable(false);        // Disable long click


    }

    @Override
    public int getItemCount() {
        return arrayList.size();
    }

    public class holder extends RecyclerView.ViewHolder {

        TextView text,text1,text2,text4;

        PinView text3;

        public holder(@NonNull View itemView) {
            super(itemView);

            text=itemView.findViewById(R.id.text_layout_booking_details2);
            text1=itemView.findViewById(R.id.text1_layout_booking_details2);
            text2=itemView.findViewById(R.id.text2_layout_booking_details2);
            text3=itemView.findViewById(R.id.text3_layout_booking_details2);
            text4=itemView.findViewById(R.id.text5_layout_booking_details2);

        }
    }
}
