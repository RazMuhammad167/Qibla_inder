package com.example.qiblafinder.activities;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;
import android.util.Log;
//
//import com.androidnetworking.AndroidNetworking;
//import com.androidnetworking.error.ANError;
//import com.androidnetworking.interfaces.JSONObjectRequestListener;
//import com.example.qiblafinder.R;
import com.example.qiblafinder.R;
import com.example.qiblafinder.adapters.PrayerAdapter;
import com.example.qiblafinder.apiClasses.Data;
import com.example.qiblafinder.apiClasses.Example;
import com.google.gson.Gson;

import org.json.JSONObject;

import java.util.ArrayList;

public class CurrentPrayerTimesActivity extends AppCompatActivity {


    RecyclerView recPrayer;
    PrayerAdapter prayerAdapter;
    ArrayList<Data> arrayList = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_current_prayertimes);


        recPrayer = findViewById(R.id.recPrayer);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getApplicationContext());
        recPrayer.setLayoutManager(linearLayoutManager);

        getPrayerTimings();

        prayerAdapter = new PrayerAdapter(arrayList, getApplicationContext());
        recPrayer.setAdapter(prayerAdapter);

//        AndroidNetworking.initialize(getApplicationContext());

    }

    public void  getPrayerTimings() {


//        AndroidNetworking.get("http://api.aladhan.com/v1/timingsByCity?city=islamabad&country=pakistan&method=8")
//                .build()
//                .getAsJSONObject(new JSONObjectRequestListener() {
//                    @Override
//                    public void onResponse(JSONObject response) {
//
//                        Gson gson = new Gson();
//
//                        Example example = gson.fromJson(response.toString(), Example.class);
//
//
//
//                        String date = example.getData().getDate().getGregorian().getDate();
//                        Log.e("TAG", "onResponse: "+date );
//
//                        String fajrTime = example.getData().getTimings().getFajr();
//                        Log.e("TAG", "onResponse: "+fajrTime);
//                        String DhuhrTime = example.getData().getTimings().getDhuhr();
//                        Log.e("TAG", "onResponse: "+DhuhrTime);
//                        String AsrTime = example.getData().getTimings().getAsr();
//                        Log.e("TAG", "onResponse: "+AsrTime);
//                        String MaghribTime = example.getData().getTimings().getMaghrib();
//                        Log.e("TAG", "onResponse: "+MaghribTime);
//                        String IshaTime = example.getData().getTimings().getIsha();
//                        Log.e("TAG", "onResponse: "+IshaTime);
//
//
//
//                        ArrayList<Data> arrayList = new ArrayList<>();
//                        arrayList.add(example.getData());
//                        prayerAdapter.setData(arrayList);
//
//                        prayerAdapter.notifyDataSetChanged();
//
//
//                    }
//
//                    @Override
//                    public void onError(ANError error) {
//                        Log.e("TAG", "onError: "+error.getErrorBody() );
//                        Log.e("TAG", "onError: "+error.getErrorDetail() );
//                        Log.e("TAG", "onError: "+error.getResponse() );
//
//                    }
//                });
//
//
    }

}


