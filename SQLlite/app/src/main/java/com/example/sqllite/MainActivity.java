package com.example.sqllite;

import androidx.appcompat.app.AppCompatActivity;

import android.content.ContentValues;
import android.database.Cursor;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    DBManager dbManager;
    EditText etUserName;
    EditText etPassword;
    int RecordID;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

         etUserName=findViewById(R.id.etUserName);
         etPassword=findViewById(R.id.etPassword);
        dbManager=new DBManager(this);
    }

    public void btnSave(View view) {

        ContentValues values=new ContentValues();
        values.put(DBManager.ColUserName,etUserName.getText().toString());
        values.put(DBManager.ColPassword,etPassword.getText().toString());
        long id=dbManager.Insert(values);
        if (id>0)
            Toast.makeText(getApplicationContext(),"Data is added and user id:"+id,Toast.LENGTH_LONG).show();
        else
            Toast.makeText(getApplicationContext(),"Cannot insert",Toast.LENGTH_LONG).show();
    }
    ArrayList<AdapterItems> listnewsData=new ArrayList<AdapterItems>();
    MyCustomAdapter myadapter;

    public void btnLoad(View view) {
        //String[] projection={"UserName","Password"};

        LoadElement();
    }
    void LoadElement()
    {
        String[] SelectionArgs={"%"+etUserName.getText().toString()+"%"};
        listnewsData.clear();
        Cursor cursor=dbManager.query(null,"UserName like ?",SelectionArgs,DBManager.ColUserName);

        if (cursor.moveToFirst()){
            String tableData="";
            do {
              /*  tableData+=cursor.getString(cursor.getColumnIndex(DBManager.ColUserName)) +","+
                      cursor.getString(cursor.getColumnIndex(DBManager.ColPassword)) +":";
                      */
                listnewsData.add(new AdapterItems(cursor.getInt(cursor.getColumnIndex(DBManager.ColID)),cursor.getString(cursor.getColumnIndex(DBManager.ColUserName)),cursor.getString(cursor.getColumnIndex(DBManager.ColPassword))));

            }
            while (cursor.moveToNext());
            Toast.makeText(getApplicationContext(),tableData,Toast.LENGTH_LONG).show();
        }

        myadapter=new MyCustomAdapter(listnewsData);

        ListView lsNews=findViewById(R.id.lvNews);
        lsNews.setAdapter(myadapter);
    }

    public void btnUpdate(View view) {
        ContentValues values=new ContentValues();
        values.put(DBManager.ColUserName,etUserName.getText().toString());
        values.put(DBManager.ColPassword,etPassword.getText().toString());
        values.put(DBManager.ColID,RecordID);
        String[] SelectionArgs={String.valueOf(RecordID)};
        dbManager.Update(values,"ID=?",SelectionArgs);
    }

    private class MyCustomAdapter extends BaseAdapter{

        public ArrayList<AdapterItems> listnewsDataAdapter;

        public MyCustomAdapter(ArrayList<AdapterItems> listnewsDataAdapter){
            this.listnewsDataAdapter=listnewsDataAdapter;
        }
        @Override
        public int getCount() {
            return listnewsDataAdapter.size();
        }

        @Override
        public Object getItem(int position) {
            return null;
        }

        @Override
        public long getItemId(int position) {
            return position;
        }

        @Override
        public View getView(int position, View convertView, ViewGroup parent) {
            LayoutInflater mInflator=getLayoutInflater();
            View myView=mInflator.inflate(R.layout.layout_ticket,null);

            final AdapterItems s=listnewsDataAdapter.get(position);

            TextView tvID=(TextView)myView.findViewById(R.id.tvID);
            tvID.setText(String.valueOf(s.ID));

            TextView tvUserName=(TextView)myView.findViewById(R.id.tvUserName);
            tvUserName.setText(s.UserName);

            TextView tvPassword=(TextView)myView.findViewById(R.id.tvPassword);
            tvPassword.setText(s.Password);

            Button btnDelete=myView.findViewById(R.id.btnDelete);
            btnDelete.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    String[] SelectionArgs={String.valueOf(s.ID)};
                    int count=dbManager.Delete("ID=?",SelectionArgs);
                    if (count>0)
                    {
                        LoadElement();
                    }
                }
            });

            Button btnUpdate=myView.findViewById(R.id.btnUpdate);
            btnUpdate.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    etUserName.setText(s.UserName);
                    etPassword.setText(s.Password);
                    RecordID=s.ID;
                }
            });
            return myView;
        }
    }
}