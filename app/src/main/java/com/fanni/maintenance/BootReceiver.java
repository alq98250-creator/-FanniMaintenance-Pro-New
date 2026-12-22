package com.fanni.maintenance;
import android.content.*;import android.database.Cursor;import android.app.*;import java.util.*;
public class BootReceiver extends BroadcastReceiver {
 public void onReceive(Context c,Intent i){
  if(!Intent.ACTION_BOOT_COMPLETED.equals(i.getAction()))return;
  Db db=new Db(c);Cursor q=db.all("jobs");AlarmManager am=(AlarmManager)c.getSystemService(Context.ALARM_SERVICE);
  while(q.moveToNext()){try{int id=(int)q.getLong(0);String title=q.getString(1)+" - "+q.getString(2);String date=q.getString(5);if(date==null||date.trim().isEmpty())continue;long at=new java.text.SimpleDateFormat("yyyy-MM-dd HH:mm",Locale.US).parse(date).getTime();if(at<=System.currentTimeMillis())continue;Intent a=new Intent(c,AlarmReceiver.class);a.putExtra("id",id).putExtra("title",title);PendingIntent p=PendingIntent.getBroadcast(c,id,a,PendingIntent.FLAG_UPDATE_CURRENT|PendingIntent.FLAG_IMMUTABLE);if(android.os.Build.VERSION.SDK_INT>=31&&am.canScheduleExactAlarms())am.setExactAndAllowWhileIdle(AlarmManager.RTC_WAKEUP,at,p);else am.setAndAllowWhileIdle(AlarmManager.RTC_WAKEUP,at,p);}catch(Exception ignored){}}
  q.close();db.close();
 }
}