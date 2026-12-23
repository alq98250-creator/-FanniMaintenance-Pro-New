package com.fanni.maintenance;
import android.content.*;import android.app.*;
public class ConfirmAlarmReceiver extends BroadcastReceiver {
 public void onReceive(Context c,Intent i){int id=i.getIntExtra("id",1);String key=i.getStringExtra("key");((NotificationManager)c.getSystemService(Context.NOTIFICATION_SERVICE)).cancel(id);Intent a=new Intent(c,AlarmReceiver.class);PendingIntent p=PendingIntent.getBroadcast(c,id,a,PendingIntent.FLAG_UPDATE_CURRENT|PendingIntent.FLAG_IMMUTABLE);((AlarmManager)c.getSystemService(Context.ALARM_SERVICE)).cancel(p);if(key!=null)c.getSharedPreferences("fanni_reminders",0).edit().remove(key+"_at").remove(key+"_title").remove(key+"_message").apply();}
}