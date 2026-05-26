package com.example.sum;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

public class MainActivity extends AppCompatActivity {

    private EditText num1;
    private EditText num2;
    private TextView result;
    private Button btn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);


        num1=findViewById(R.id.numOne);
        num2=findViewById(R.id.numTwo);
        result=findViewById(R.id.result);
        btn=findViewById(R.id.btnCalc);


        btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                String first=num1.getText().toString();
                String second=num2.getText().toString();

                int fst=Integer.parseInt(first);
                int scnd=Integer.parseInt(second);

                int sum=fst+scnd;

                String totalsum=String.valueOf(sum);
                result.setText(totalsum);

            }
        });

    }
}
