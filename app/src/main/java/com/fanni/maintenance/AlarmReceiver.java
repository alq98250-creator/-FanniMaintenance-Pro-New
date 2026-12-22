package com.fanni.maintenance;
import android.app.*;import android.content.*;import android.os.*;import androidx.core.app.NotificationCompat;
public class AlarmReceiver extends BroadcastReceiver {
 public void onReceive(Context c,Intent i){
  int id=i.getIntExtra("id",1);String title=i.getStringExtra("title");if(title==null)title="موعد صيانة";
  NotificationManager nm=(NotificationManager)c.getSystemService(Context.NOTIFICATION_SERVICE);
  if(Build.VERSION.SDK_INT>=26)nm.createNotificationChannel(new NotificationChannel("fanni_alarm","تنبيهات المواعيد",NotificationManager.IMPORTANCE_HIGH));
  Intent ok=new Intent(c,ConfirmAlarmReceiver.class);ok.putExtra("id",id);
  PendingIntent pi=PendingIntent.getBroadcast(c,id,ok,PendingIntent.FLAG_UPDATE_CURRENT|PendingIntent.FLAG_IMMUTABLE);
  Notification n=new NotificationCompat.Builder(c,"fanni_alarm").setSmallIcon(android.R.drawable.ic_lock_idle_alarm).setContentTitle(title).setContentText("أكد الموعد لإيقاف تكرار التنبيه").setPriority(NotificationCompat.PRIORITY_MAX).setOngoing(true).addAction(0,"تأكيد الموعد",pi).build();nm.notify(id,n);
  AlarmManager am=(AlarmManager)c.getSystemService(Context.ALARM_SERVICE);Intent again=new Intent(c,AlarmReceiver.class);again.putExtra("title",title).putExtra("id",id);
  PendingIntent repeat=PendingIntent.getBroadcast(c,id,again,PendingIntent.FLAG_UPDATE_CURRENT|PendingIntent.FLAG_IMMUTABLE);
  am.set(AlarmManager.RTC_WAKEUP,System.currentTimeMillis()+60000,repeat);
 }
}