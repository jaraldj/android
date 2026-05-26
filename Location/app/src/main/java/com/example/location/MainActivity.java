package com.example.location;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;

import android.Manifest;
import android.content.pm.PackageManager;
import android.location.Location;
import android.location.LocationManager;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {

    TextView tvDisplay;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        tvDisplay=findViewById(R.id.tvDisplay);
    }

    public void btnLocation(View view) {
        CheckUserPermisions();
    }

    private void CheckUserPermisions() {
        if (Build.VERSION.SDK_INT >= 23){
            if (ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION) !=
                    PackageManager.PERMISSION_GRANTED){
                requestPermissions(new String[]{
                        Manifest.permission.ACCESS_FINE_LOCATION},
                        REQUEST_CODE_ASK_PERMISSION);
                return;
            }
        }
        GetLocation();
    }
    //get acces to location permission
    final private int REQUEST_CODE_ASK_PERMISSION = 123;

    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults){
        switch (requestCode){
            case REQUEST_CODE_ASK_PERMISSION:
                if (grantResults[0]== PackageManager.PERMISSION_GRANTED){
                    GetLocation(); //init the contact list
                } else {
                    //permision denied
                    Toast.makeText(this,"You Denied the Location Acess",Toast.LENGTH_LONG).show();
                }
                break;
            default:
                super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        }
    }


    void GetLocation(){
        LocationManager lm=(LocationManager) getSystemService(LOCATION_SERVICE);
        Location location=lm.getLastKnownLocation(LocationManager.GPS_PROVIDER);


        tvDisplay.setText("long:"+ String.valueOf(location.getLongitude())+ ",lat:"+ String.valueOf( location.getLatitude()));
    }
}