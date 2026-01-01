package com.example.qiblafinder.activities;

import androidx.appcompat.app.AppCompatActivity;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import com.example.qiblafinder.R;
import com.example.qiblafinder.myUtils.MyUtils;

public class TasbeehActivity extends AppCompatActivity {
    TextView tvCounter;
    Button btnCountTasbeeh,btnReset;
    private int counter = 0;


    private static final String PREFS_NAME = "my_prefs";
    String stringCounter = String.valueOf(counter);


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_tasbeeh);
        tvCounter = findViewById(R.id.tvCounter);
        btnCountTasbeeh = findViewById(R.id.btnCountTasbeeh);
        btnReset = findViewById(R.id.btnReset);



        MyUtils.init(getApplicationContext());

        counter = MyUtils.getInstance().getCount();
        tvCounter.setText(String.valueOf(counter));

        btnCountTasbeeh.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                counter++;
                tvCounter.setText(String.valueOf(counter));


            }
        });
        btnReset.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                counter = 0;
                tvCounter.setText(String.valueOf(counter));

            }
        });

    }

    @Override
    protected void onPause(){
        super.onPause();
        MyUtils.getInstance().saveCount(counter);
    }

}