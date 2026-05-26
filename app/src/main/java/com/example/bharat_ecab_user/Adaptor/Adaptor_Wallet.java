package com.example.bharat_ecab_user.Adaptor;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;

import com.example.bharat_ecab_user.Model.Model_Wallet;
import com.example.bharat_ecab_user.R;

import java.util.ArrayList;
import java.util.Collections;

public class Adaptor_Wallet extends RecyclerView.Adapter<Adaptor_Wallet.holder> {
    ArrayList<Model_Wallet> arrayList;

    Context context;

    public Adaptor_Wallet(ArrayList<Model_Wallet> arrayList, Context context) {
        Collections.reverse(arrayList);
        this.arrayList = arrayList;
        this.context = context;
    }

    @NonNull
    @Override
    public Adaptor_Wallet.holder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        View view= LayoutInflater.from(context).inflate(R.layout.layout_wallet,parent,false);

        return new holder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull Adaptor_Wallet.holder holder, int position) {

        holder.Date_wallet_layout.setText(arrayList.get(position).getText1());
        holder.Type_wallet_layout.setText(arrayList.get(position).getText());
        holder.payment_wallet.setText(arrayList.get(position).getText2());
        holder.price_wallet_layout.setText("₹"+arrayList.get(position).getAmount());

        if (arrayList.get(position).getText().equals("debit")) {
            holder.Type_wallet_layout.setTextColor(ContextCompat.getColor(context, R.color.red));
        } else if (arrayList.get(position).getText().equals("credit")) {
            holder.Type_wallet_layout.setTextColor(ContextCompat.getColor(context, R.color.green));
        }


    }

    @Override
    public int getItemCount() {
        return arrayList.size();
    }

    public class holder extends RecyclerView.ViewHolder {

        TextView Date_wallet_layout,payment_wallet,Type_wallet_layout,price_wallet_layout;
        public holder(@NonNull View itemView) {
            super(itemView);
            payment_wallet=itemView.findViewById(R.id.Time_wallet_layout);
            Date_wallet_layout=itemView.findViewById(R.id.Date_wallet_layout);
            price_wallet_layout=itemView.findViewById(R.id.price_wallet_layout);
            Type_wallet_layout=itemView.findViewById(R.id.Type_wallet_layout);
        }
    }
}
