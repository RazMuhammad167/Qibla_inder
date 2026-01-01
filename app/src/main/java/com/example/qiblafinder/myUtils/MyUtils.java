package com.example.qiblafinder.myUtils;

import android.content.Context;
import android.content.SharedPreferences;
//
//import com.androidnetworking.AndroidNetworking;
//import com.androidnetworking.common.Priority;
//import com.androidnetworking.error.ANError;
//import com.androidnetworking.interfaces.JSONObjectRequestListener;
import com.example.qiblafinder.apiClasses.Data;
import com.example.qiblafinder.apiClasses.Example;
import com.google.gson.Gson;

import org.json.JSONObject;

public class MyUtils {
    private static final String PREFS_NAME = "my_prefs";
    private SharedPreferences prefs;


    private MyUtils(Context context) {
        prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
    }

    private static MyUtils instance;

    public static MyUtils init(Context context) {
        if (instance == null) {
            instance = new MyUtils(context);
        }
        return instance;
    }

    public static MyUtils getInstance() {
        return instance;
    }


    public void saveCount(int count) {
        SharedPreferences.Editor editor = prefs.edit();
        editor.putInt("count", count);
        editor.apply();
    }


    public int getCount() {
        return prefs.getInt("count", 0);
    }



}





