package com.example.sharedreference;

import android.content.Context;
import android.content.SharedPreferences;

public class SharedRef {
    private final Object SharedRef;
    SharedPreferences ShredRef;

    public SharedRef(Context context){
        SharedRef=context.getSharedPreferences("myRef", Context.MODE_PRIVATE);
    }
    public void SaveData(String UserName,String Password){
        SharedPreferences.Editor editor=SharedRef.edit();
        editor.putString("UserName", UserName);
        editor.putString("Password", Password);
        editor.commit();
    }

    private static SharedPreferences.Editor edit() {
    }
}
