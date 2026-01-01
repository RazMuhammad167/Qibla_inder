//package com.example.qiblafinder.retrofitClass;
//
//import com.example.qiblafinder.interfaces.PrayerTimeApi;
//
//import retrofit2.Retrofit;
//import retrofit2.converter.gson.GsonConverterFactory;
//
//public class retrofitInstance {
//    private static final String BASE_URL = "http://api.aladhan.com/v1/calendar/";
//
//    private PrayerTimeApi prayerTimeApi;
//
//    private void initRetrofit() {
//        Retrofit retrofit = new Retrofit.Builder()
//                .baseUrl(BASE_URL)
//                .addConverterFactory(GsonConverterFactory.create())
//                .build();
//
//        prayerTimeApi = retrofit.create(PrayerTimeApi.class);
//    }
//}
