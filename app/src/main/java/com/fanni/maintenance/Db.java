package com.fanni.maintenance;
import android.content.*;import android.database.*;import android.database.sqlite.*;
public class Db extends SQLiteOpenHelper {
 public Db(Context c){super(c,"fanni.db",null,2);}
 public void onCreate(SQLiteDatabase d){
  d.execSQL("CREATE TABLE customers(id INTEGER PRIMARY KEY AUTOINCREMENT,name TEXT,phone TEXT,notes TEXT)");
  d.execSQL("CREATE TABLE jobs(id INTEGER PRIMARY KEY AUTOINCREMENT,customer TEXT,device TEXT,fault TEXT,status TEXT,appointment TEXT,notes TEXT,parts TEXT,cost REAL,paid REAL)");
 }
 public void onUpgrade(SQLiteDatabase d,int old,int now){
  if(old<2){d.execSQL("ALTER TABLE jobs ADD COLUMN parts TEXT DEFAULT ''");d.execSQL("ALTER TABLE jobs ADD COLUMN cost REAL DEFAULT 0");d.execSQL("ALTER TABLE jobs ADD COLUMN paid REAL DEFAULT 0");}
 }
 public long addCustomer(String n,String p,String x){ContentValues v=new ContentValues();v.put("name",n);v.put("phone",p);v.put("notes",x);return getWritableDatabase().insert("customers",null,v);}
 public void updateCustomer(long id,String n,String p,String x){ContentValues v=new ContentValues();v.put("name",n);v.put("phone",p);v.put("notes",x);getWritableDatabase().update("customers",v,"id=?",new String[]{String.valueOf(id)});}
 public long addJob(String c,String d,String f,String s,String a,String n,String parts,double cost,double paid){ContentValues v=new ContentValues();v.put("customer",c);v.put("device",d);v.put("fault",f);v.put("status",s);v.put("appointment",a);v.put("notes",n);v.put("parts",parts);v.put("cost",cost);v.put("paid",paid);return getWritableDatabase().insert("jobs",null,v);}
 public void updateJob(long id,String c,String d,String f,String s,String a,String n,String parts,double cost,double paid){ContentValues v=new ContentValues();v.put("customer",c);v.put("device",d);v.put("fault",f);v.put("status",s);v.put("appointment",a);v.put("notes",n);v.put("parts",parts);v.put("cost",cost);v.put("paid",paid);getWritableDatabase().update("jobs",v,"id=?",new String[]{String.valueOf(id)});}
 public Cursor all(String t){return getReadableDatabase().rawQuery("SELECT * FROM "+t+" ORDER BY id DESC",null);}
 public Cursor searchJobs(String q){return getReadableDatabase().rawQuery("SELECT * FROM jobs WHERE customer LIKE ? OR device LIKE ? OR fault LIKE ? ORDER BY id DESC",new String[]{"%"+q+"%","%"+q+"%","%"+q+"%"});}
 public void delete(String t,long id){getWritableDatabase().delete(t,"id=?",new String[]{String.valueOf(id)});}
 public int count(String t){Cursor c=getReadableDatabase().rawQuery("SELECT COUNT(*) FROM "+t,null);int n=c.moveToFirst()?c.getInt(0):0;c.close();return n;}
 public int countStatus(String s){Cursor c=getReadableDatabase().rawQuery("SELECT COUNT(*) FROM jobs WHERE status=?",new String[]{s});int n=c.moveToFirst()?c.getInt(0):0;c.close();return n;}
}