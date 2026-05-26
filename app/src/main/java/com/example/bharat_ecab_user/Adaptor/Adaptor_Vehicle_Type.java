package com.example.bharat_ecab_user.Adaptor;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.bharat_ecab_user.Model.Model_Vehicle_Type;
import com.example.bharat_ecab_user.R;

import java.util.ArrayList;

public class Adaptor_Vehicle_Type extends RecyclerView.Adapter<Adaptor_Vehicle_Type.holder> {

    ArrayList<Model_Vehicle_Type> arrayList;
    Context context;
    OnItemClickListener listener;

    public interface OnItemClickListener {
        void onItemClick(String id, String text, String nopas);
    }

    public Adaptor_Vehicle_Type(ArrayList<Model_Vehicle_Type> arrayList, Context context, OnItemClickListener listener) {
        this.arrayList = arrayList;
        this.context = context;
        this.listener = listener;
    }

    @NonNull
    @Override
    public holder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.layout_vehicle_type_recycle, parent, false);
        return new holder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull holder holder, int position) {
        Model_Vehicle_Type item = arrayList.get(position);
        holder.text.setText(item.getText());

        holder.itemView.setOnClickListener(v -> {
            listener.onItemClick(item.getId(), item.getText(),item.getNopas());
        });
    }

    @Override
    public int getItemCount() {
        return arrayList.size();
    }

    public class holder extends RecyclerView.ViewHolder {
        TextView text;

        public holder(@NonNull View itemView) {
            super(itemView);
            text = itemView.findViewById(R.id.text_vehicle_type);
        }
    }
}
