package com.example.qiblafinder.activities;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.util.Log;
//
//import com.androidnetworking.AndroidNetworking;
//import com.androidnetworking.error.ANError;
//import com.androidnetworking.interfaces.ParsedRequestListener;
import com.example.qiblafinder.R;
import com.example.qiblafinder.ramandanapiclasses.RazPrayer;

import java.util.List;

public class RamadanPrayerTimeActivity extends AppCompatActivity {

    double latitude ;
    double longitude;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_ramadan_prayer_time);




        getMonthlyCalendar( latitude,  longitude);
        getMonthlyCalendar(51.508515, -0.1254872);



    }



    public void getMonthlyCalendar(double latitude, double longitude) {

        int year = 2023;
        int month = 3;

        String url = "http://api.aladhan.com/v1/calendar/" + year + "/" + month + "?latitude=" + latitude + "&longitude=" + longitude + "&method=2";
//        AndroidNetworking.get(url)
//                .build()
//                .getAsObject(RazPrayer.class, new ParsedRequestListener<RazPrayer>() {
//                    @Override
//                    public void onResponse(RazPrayer response) {
//                        // Handle successful response here
//                        List<RazPrayer.Data> data = response.getData(month + "");
//                        for (RazPrayer.Data prayerData : data) {
//
//
////                            String date = prayerData.getDate();
//
//                            RazPrayer.Data.Timings timings = prayerData.getTimings();
//                            String date =prayerData.getDate().getGregorian().getDate();
//                            Log.e("TAG", "onResponse: "+date );
//                            String fajrTime = timings.getFajr();
//                            Log.e("TAG", "onResponse: "+fajrTime );
//                            String dhuhrTime = timings.getDhuhr();
//                            Log.e("TAG", "onResponse: "+dhuhrTime );
//
//                            String asrTime = timings.getAsr();
//                            Log.e("TAG", "onResponse: "+asrTime );
//
//                            String maghribTime = timings.getMaghrib();
//                            Log.e("TAG", "onResponse: "+maghribTime );
//
//                            String ishaTime = timings.getIsha();
//                            Log.e("TAG", "onResponse: "+ishaTime );
//
//                            // Process the prayer data here
//                        }
//                    }
//
//                    @Override
//                    public void onError(ANError anError) {
//                        // Handle error here
//                    }
//                });

    }




}