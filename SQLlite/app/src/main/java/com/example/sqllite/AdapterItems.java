package com.example.sqllite;

public class AdapterItems {
    public int ID;
    public String UserName;
    public String Password;
    //for new details
    AdapterItems(int ID, String UserName,String Password)
    {
        this.ID=ID;
        this.UserName=UserName;
        this.Password=Password;
    }
}
