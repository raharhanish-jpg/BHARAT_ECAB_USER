package com.example.bharat_ecab_user.Adaptor;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.bharat_ecab_user.Model.Model_Home_Fragment;
import com.example.bharat_ecab_user.R;

import java.util.ArrayList;
import java.util.Collections;

public class Adaptor_Home_Fragment extends RecyclerView.Adapter<Adaptor_Home_Fragment.holder> {

    ArrayList<Model_Home_Fragment> arrayList;

    Context context;

    public Adaptor_Home_Fragment(ArrayList<Model_Home_Fragment> arrayList, Context context) {
        Collections.reverse(arrayList);
        this.arrayList = arrayList;
        this.context = context;
    }

    @NonNull
    @Override
    public Adaptor_Home_Fragment.holder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        View view= LayoutInflater.from(context).inflate(R.layout.layout_home_fragment,parent,false);

        return new holder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull Adaptor_Home_Fragment.holder holder, int position) {

        holder.text.setText(arrayList.get(position).getText());
        holder.text1.setText(arrayList.get(position).getText1());

    }

    @Override
    public int getItemCount() {
        return arrayList.size();
    }

    public class holder extends RecyclerView.ViewHolder {

        TextView text,text1;

        public holder(@NonNull View itemView) {
            super(itemView);

            text=itemView.findViewById(R.id.text_home_fragment);
            text1=itemView.findViewById(R.id.text1_home_fragment);
        }
    }
}
