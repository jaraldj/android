package com.example.seekbar;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.view.View;
import android.widget.SeekBar;
import android.widget.TextView;

public class MainActivity extends AppCompatActivity {
SeekBar sb1;
int MaxCounter=100;
TextView tvCounter;
myHandler handle;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        sb1=findViewById(R.id.sb1);
        handle=new myHandler();
        sb1.setMax(MaxCounter);
        tvCounter=findViewById(R.id.tvCounter);
    }
    boolean IsRunning=false;
    int CounterUp=0;

    public void btnStart(View view) {
        IsRunning=true;
        myThread t=new myThread();
        t.start();
    }

    public void btnStop(View view) {
        IsRunning=false;
    }

    class myThread extends Thread{

        @Override
        public void run(){
            while (IsRunning){

                if (MaxCounter<=MaxCounter){
//call ui
                    /**
                    runOnUiThread(new Runnable() {
                        @Override
                        public void run() {

                        }
                    });
                     **/
                    //handler
                    Message msg=handle.obtainMessage();
                    Bundle b=new Bundle();
                    b.putInt("counter",CounterUp);
                    msg.setData(b);
                    handle.sendMessage(msg);

                    CounterUp=CounterUp+1;

                    try {
                        Thread.sleep(1000);
                    } catch (InterruptedException e){
                        e.printStackTrace();
                    }
                }
            }
        }

    }

    class myHandler extends Handler{
        public void handleMessage(Message msg){
            int count=msg.getData().getInt("counter");
            sb1.setProgress(CounterUp);
            tvCounter.setText("Counter"+ CounterUp);
        }
    }
}