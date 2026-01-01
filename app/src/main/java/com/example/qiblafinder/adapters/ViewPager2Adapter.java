package com.example.qiblafinder.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.qiblafinder.R;
import com.example.qiblafinder.modelClasses.AsmaulHusna;

import java.util.ArrayList;

public class ViewPager2Adapter extends RecyclerView.Adapter<ViewPager2Adapter.ViewHolder> {

    ArrayList<AsmaulHusna> arrayList = new ArrayList();
    Context context;

public ViewPager2Adapter(ArrayList<AsmaulHusna> arrayList,Context context){
    this.arrayList = arrayList;
    this.context = context;

}


    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.items_viewpager2_layout,parent,false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        holder.tvNames.setText( arrayList.get(position).getName());
        holder.tvMeaning.setText(arrayList.get(position).getEnglish());


    }

    @Override
    public int getItemCount() {
        return arrayList.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvNames,tvMeaning;
        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvNames = itemView.findViewById(R.id.tvNames);
            tvMeaning = itemView.findViewById(R.id.tvMeaning);
        }
    }
}
