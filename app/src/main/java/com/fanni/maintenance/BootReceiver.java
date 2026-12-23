package com.fanni.maintenance;
import android.content.*;import android.app.*;import android.os.*;import java.util.*;
public class BootReceiver extends BroadcastReceiver {
 public void onReceive(Context c,Intent i){
  if(!Intent.ACTION_BOOT_COMPLETED.equals(i.getAction()))return;
  android.content.SharedPreferences p=c.getSharedPreferences("fanni_reminders",0);
  for(String key:p.getAll().keySet()){if(!key.endsWith("_at"))continue;String id=key.substring(0,key.length()-3);long at=p.getLong(key,0);if(at<=0)continue;int n=id.hashCode();String title=p.getString(id+"_title","موعد صيانة");String message=p.getString(id+"_message","لديك موعد صيانة يحتاج إلى المتابعة");
   Intent a=new Intent(c,AlarmReceiver.class).putExtra("id",n).putExtra("key",id).putExtra("title",title).putExtra("message",message);PendingIntent pi=PendingIntent.getBroadcast(c,n,a,PendingIntent.FLAG_UPDATE_CURRENT|PendingIntent.FLAG_IMMUTABLE);AlarmManager am=(AlarmManager)c.getSystemService(Context.ALARM_SERVICE);long when=Math.max(at,System.currentTimeMillis()+60000L);if(Build.VERSION.SDK_INT>=31&&am.canScheduleExactAlarms())am.setExactAndAllowWhileIdle(AlarmManager.RTC_WAKEUP,when,pi);else am.setAndAllowWhileIdle(AlarmManager.RTC_WAKEUP,when,pi);
  }
 }
}