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
import com.example.qiblafinder.apiClasses.Timings;
import com.example.qiblafinder.ramandanapiclasses.RazPrayer;

import java.util.ArrayList;

public class RamadanAdapter extends RecyclerView.Adapter<RamadanAdapter.MyViewHolder>{
Context context;
ArrayList<Data> mMonthlyPrayerTimes;



public RamadanAdapter(Context context,ArrayList<Data> mMonthlyPrayerTimes){
    this.context = context;
    this.mMonthlyPrayerTimes= mMonthlyPrayerTimes;
}
    public void setData(ArrayList<Data> dataList) {
        this.mMonthlyPrayerTimes.clear();
        this.mMonthlyPrayerTimes.addAll(dataList);
        notifyDataSetChanged();
    }


    @NonNull
    @Override
    public RamadanAdapter.MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
    View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_ramadan_layout,parent,false);

        return new MyViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull RamadanAdapter.MyViewHolder holder, int position) {
    holder.tvRamadanDate.setText(mMonthlyPrayerTimes.get(position).getDate().getGregorian().getDate());
    holder.Ramadan_fajr.setText(mMonthlyPrayerTimes.get(position).getTimings().getFajr());

//    holder.Ramadan_Duhar.setText(mMonthlyPrayerTimes.get(position).getTimings().getDhuhr());
//    holder.Ramadan_Asar.setText(mMonthlyPrayerTimes.get(position).getTimings().getAsr());

    holder.Ramadan_Maghrib.setText(mMonthlyPrayerTimes.get(position).getTimings().getMaghrib());

//    holder.Ramadan_Isha.setText(mMonthlyPrayerTimes.get(position).getTimings().getIsha());

    }

    @Override
    public int getItemCount() {
        return mMonthlyPrayerTimes.size();
    }



    public class MyViewHolder extends RecyclerView.ViewHolder {

        TextView tvRamadanDate,Ramadan_fajr,Ramadan_Duhar,Ramadan_Asar,Ramadan_Maghrib,Ramadan_Isha;

        public MyViewHolder(@NonNull View itemView) {
            super(itemView);

            tvRamadanDate = itemView.findViewById(R.id.tvRamadanDate);
            Ramadan_fajr = itemView.findViewById(R.id.Ramadan_fajr);
            Ramadan_Duhar = itemView.findViewById(R.id.Ramadan_Duhar);
            Ramadan_Asar = itemView.findViewById(R.id.Ramadan_Asar);
            Ramadan_Maghrib = itemView.findViewById(R.id.Ramadan_Maghrib);
            Ramadan_Isha = itemView.findViewById(R.id.Ramadan_Isha);
        }
    }
}
