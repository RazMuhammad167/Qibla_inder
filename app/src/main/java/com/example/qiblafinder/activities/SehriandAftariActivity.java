package com.example.qiblafinder.activities;

import static androidx.appcompat.widget.AppCompatDrawableManager.get;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;
import android.util.Log;
//
//import com.androidnetworking.AndroidNetworking;
//import com.androidnetworking.common.Priority;
//import com.androidnetworking.error.ANError;
//import com.androidnetworking.interfaces.JSONObjectRequestListener;
//import com.androidnetworking.interfaces.ParsedRequestListener;
import com.example.qiblafinder.R;
import com.example.qiblafinder.adapters.PrayerAdapter;
import com.example.qiblafinder.adapters.RamadanAdapter;
import com.example.qiblafinder.apiClasses.Data;
import com.example.qiblafinder.apiClasses.Example;
import com.example.qiblafinder.ramandanapiclasses.RazPrayer;
import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.Calendar;

public class SehriandAftariActivity extends AppCompatActivity {
    RecyclerView recMonthlyPrayer;
    RamadanAdapter ramadanAdapter;
    ArrayList<Data> mMonthlyPrayerTimes = new ArrayList<>();



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_sehriand_aftari);


        recMonthlyPrayer = findViewById(R.id.recMonthlyPrayer);


        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getApplicationContext());
        recMonthlyPrayer.setLayoutManager(linearLayoutManager);


        ramadanAdapter = new RamadanAdapter( getApplicationContext(),mMonthlyPrayerTimes);
        recMonthlyPrayer.setAdapter(ramadanAdapter);


        getPrayerTimings();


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
//
//                        String MaghribTime = example.getData().getTimings().getMaghrib();
//                        Log.e("TAG", "onResponse: "+MaghribTime);
//
//
//
//
//                        ArrayList<Data> mMonthlyPrayerTimes = new ArrayList<>();
//                        mMonthlyPrayerTimes.add(example.getData());
//                        ramadanAdapter.setData(mMonthlyPrayerTimes);
//
//                        ramadanAdapter.notifyDataSetChanged();
//
//
//                    }
//
//                    @Override
//                    public void onError(ANError error) {
//                        Log.e("TAG", "onError: "+error.getErrorBody() );
//
//                    }
//                });


    }

}




