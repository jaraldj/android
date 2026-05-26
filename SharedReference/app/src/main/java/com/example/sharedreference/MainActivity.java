package com.example.sharedreference;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.View;
import android.widget.EditText;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
    }

    public void btnSave(View view) {
        EditText etUserName=findViewById(R.id.etUserName);
        EditText etPassword=findViewById(R.id.etPassword);
        SharedRef sharedRef=new SharedRef(this);
        sharedRef.SaveData(etUserName.getText().toString(),etPassword.getText().toString());
    }
}