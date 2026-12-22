package com.fanni.maintenance;
import android.content.*;import android.database.*;import android.database.sqlite.*;
public class Db extends SQLiteOpenHelper {
 public Db(Context c){super(c,"fanni.db",null,1);}
 public void onCreate(SQLiteDatabase d){
  d.execSQL("CREATE TABLE customers(id INTEGER PRIMARY KEY AUTOINCREMENT,name TEXT,phone TEXT,notes TEXT)");
  d.execSQL("CREATE TABLE jobs(id INTEGER PRIMARY KEY AUTOINCREMENT,customer TEXT,device TEXT,fault TEXT,status TEXT,appointment TEXT,notes TEXT)");
 }
 public void onUpgrade(SQLiteDatabase d,int o,int n){}
 public void addCustomer(String n,String p,String x){ContentValues v=new ContentValues();v.put("name",n);v.put("phone",p);v.put("notes",x);getWritableDatabase().insert("customers",null,v);}
 public void addJob(String c,String d,String f,String s,String a,String n){ContentValues v=new ContentValues();v.put("customer",c);v.put("device",d);v.put("fault",f);v.put("status",s);v.put("appointment",a);v.put("notes",n);getWritableDatabase().insert("jobs",null,v);}
 public Cursor all(String t){return getReadableDatabase().rawQuery("SELECT * FROM "+t+" ORDER BY id DESC",null);}
 public void delete(String t,long id){getWritableDatabase().delete(t,"id=?",new String[]{String.valueOf(id)});}
}