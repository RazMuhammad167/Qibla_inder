package com.example.qiblafinder.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.qiblafinder.R;
import com.example.qiblafinder.apiClasses.Data;

import java.util.ArrayList;

public class PrayerAdapter extends RecyclerView.Adapter<PrayerAdapter.MyViewHolder> {
    Context context;
    ArrayList<Data> arrayList;

    public PrayerAdapter(ArrayList<Data> arrayList,Context context){
        this.context = context;
        this.arrayList = arrayList;
    }
    public void setData(ArrayList<Data> dataList) {
        this.arrayList.clear();
        this.arrayList.addAll(dataList);
        notifyDataSetChanged();
    }




    @NonNull
    @Override
    public MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_prayer_layout,parent,false);

        return new MyViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull MyViewHolder holder, int position) {

        holder.tvPrayerDate.setText(arrayList.get(position).getDate().getGregorian().getDate());
        holder.tvFajr.setText(arrayList.get(position).getTimings().getFajr());
        holder.tvZuhr.setText(arrayList.get(position).getTimings().getDhuhr());
        holder.tvAsar.setText(arrayList.get(position).getTimings().getAsr());
        holder.tvMaghrib.setText(arrayList.get(position).getTimings().getMaghrib());
        holder.tvEsha.setText(arrayList.get(position).getTimings().getIsha());

    }

    @Override
    public int getItemCount() {
        return arrayList.size();
    }

    public class MyViewHolder extends RecyclerView.ViewHolder {

        TextView  tvPrayerDate,tvFajr,tvZuhr , tvAsar, tvMaghrib, tvEsha;

        public MyViewHolder(@NonNull View itemView) {
            super(itemView);

            tvPrayerDate = itemView.findViewById(R.id.tvPrayerDate);

            tvFajr = itemView.findViewById(R.id.tvFajr);
            tvZuhr = itemView.findViewById(R.id.tvZuhr);
            tvAsar = itemView.findViewById(R.id.tvAsar);
            tvMaghrib = itemView.findViewById(R.id.tvMaghrib);
            tvEsha = itemView.findViewById(R.id.tvEsha);
        }
    }
}
