package com.example.input;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {

    private EditText title;
    private EditText amount;
    private Button btnAdd;
    private TextView titleResult;
    private TextView amountResult;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        title=findViewById(R.id.title);
        amount=findViewById(R.id.amount);
        btnAdd=findViewById(R.id.adddata);

        titleResult=findViewById(R.id.title_result);
        amountResult=findViewById(R.id.amount_result);


        btnAdd.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                String mTitle=title.getText().toString();
                String mAmount=amount.getText().toString();

                titleResult.setText(mTitle);
                amountResult.setText(mAmount);

                Toast.makeText(getApplicationContext(),"Data Added",Toast.LENGTH_SHORT).show();
            }
        });
    }
}
