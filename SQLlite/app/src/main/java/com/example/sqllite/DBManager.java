package com.example.sqllite;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.database.sqlite.SQLiteQueryBuilder;
import android.widget.Button;
import android.widget.Toast;

 public class DBManager {
        private SQLiteDatabase sqlDB;
        static final String DBName="Students";
        static final String TableName="Logind";
        static final String ColUserName="UserName";
        static final String ColPassword="Password";
        static final String ColID="ID";
        static final int DBVersion=1;
        //create table Logins
        static final String CreateTable="Create table IF NOT EXISTS " +TableName+
                "(ID integer PRIMARY KEY AUTOINCREMENT,"+ ColUserName+
                " text,"+ ColPassword +" text);";

        static class DatabaseHelperUser extends SQLiteOpenHelper {
            Context context;
            DatabaseHelperUser(Context context){
                super(context,DBName,null,DBVersion);
                this.context=context;
            }

            @Override
            public void onCreate(SQLiteDatabase db) {

                db.execSQL(CreateTable);
                Toast.makeText(context,"Table is created",Toast.LENGTH_LONG).show();
            }

            @Override
            public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
                db.execSQL("Drop table IF EXISTS "+ TableName);
                onCreate(db);
            }
        }
        public DBManager(Context context){
            DatabaseHelperUser db=new DatabaseHelperUser(context);
            sqlDB=db.getWritableDatabase();
        }

     public long Insert(ContentValues values) {
           long ID= sqlDB.insert(TableName,"",values);
         return ID;
     }
    //select username password from logins where ID=1
     public Cursor query(String[] Projection,String Selection,String[] SelectionArgs,String SortOrder){
         SQLiteQueryBuilder qb= new SQLiteQueryBuilder();
         qb.setTables(TableName);

         Cursor cursor=qb.query(sqlDB,Projection,Selection,SelectionArgs,null,null,SortOrder);
         return cursor;
     }
     public int Delete(String Selection,String[] SelectionArgs){
            int count=sqlDB.delete(TableName,Selection,SelectionArgs);
            return count;
     }
     public int Update(ContentValues values,String Selection,String[] SelectionArgs)
     {
         int count=sqlDB.update(TableName,values,Selection,SelectionArgs);
         return count;
     }
 }


