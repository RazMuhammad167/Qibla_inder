package com.example.qiblafinder.activities;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.Bundle;
import android.view.animation.Animation;
import android.view.animation.RotateAnimation;
import android.widget.ImageView;

import com.example.qiblafinder.R;

public class QiblaActivity extends AppCompatActivity  implements SensorEventListener {

    ImageView imgQibla;



    SensorManager sensorManager;
    Sensor sensorAccelerometer;
    Sensor sensorMagneticField;


    long DEFAULT_INTERVAL_IN_MILLISECONDS = 1000L;
    long DEFAULT_MAX_WAIT_TIME = DEFAULT_INTERVAL_IN_MILLISECONDS * 5;

    private float[] mGravity = new float[3];
    private float[] mGeomagnetic = new float[3];

    private float azimuth = 0f;
    private float currentAzimuth = 0f;




    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_qibla);


        imgQibla = findViewById(R.id.imgQibla);
        buildSensors();

    }


    private void buildSensors() {

        sensorManager = (SensorManager) getSystemService(Context.SENSOR_SERVICE);

        if (sensorManager.getDefaultSensor(Sensor.TYPE_ACCELEROMETER) != null && sensorManager.getDefaultSensor(
                Sensor.TYPE_MAGNETIC_FIELD
        ) != null
        ) {
            sensorAccelerometer = sensorManager.getDefaultSensor(Sensor.TYPE_ACCELEROMETER);

            sensorManager.registerListener(
                    this,
                    sensorAccelerometer,
                    SensorManager.SENSOR_DELAY_GAME
            );

            sensorMagneticField = sensorManager.getDefaultSensor(Sensor.TYPE_MAGNETIC_FIELD);

            sensorManager.registerListener(
                    this,
                    sensorMagneticField,
                    SensorManager.SENSOR_DELAY_GAME
            );
        }
    }

    @Override
    public void onSensorChanged(SensorEvent sensorEvent) {

        float alpha = 0.97f;

        if (sensorEvent.sensor.getType() == Sensor.TYPE_ACCELEROMETER) {
            mGravity[0] = alpha * mGravity[0] + (1 - alpha) * sensorEvent.values[0];
            mGravity[1] = alpha * mGravity[1] + (1 - alpha) * sensorEvent.values[1];
            mGravity[2] = alpha * mGravity[2] + (1 - alpha) * sensorEvent.values[2];
        }
        if (sensorEvent.sensor.getType() == Sensor.TYPE_MAGNETIC_FIELD) {
            mGeomagnetic[0] =
                    alpha * mGeomagnetic[0] + (1 - alpha) * sensorEvent.values[0];
            mGeomagnetic[1] =
                    alpha * mGeomagnetic[1] + (1 - alpha) * sensorEvent.values[1];
            mGeomagnetic[2] =
                    alpha * mGeomagnetic[2] + (1 - alpha) * sensorEvent.values[2];
        }

        float[] R = new float[9];
        float[] I = new float[9];

        Boolean success =
                SensorManager.getRotationMatrix(R, I, mGravity, mGeomagnetic);

        if (success) {
            float[] orientation = new float[3];
            SensorManager.getOrientation(R, orientation);

            azimuth = (float) Math.toDegrees(orientation[0]);
            azimuth = (azimuth + 360) % 360;

            Animation animation = new RotateAnimation(
                    currentAzimuth, azimuth,
                    Animation.RELATIVE_TO_SELF, 0.5f,
                    Animation.RELATIVE_TO_SELF, 0.5f
            );
            currentAzimuth = azimuth;
            animation.setDuration(1000);
            animation.setRepeatCount(0);
            animation.setFillAfter(true);

            imgQibla.startAnimation(animation);


        }

    }

    @Override
    public void onAccuracyChanged(Sensor sensor, int i) {

    }



}