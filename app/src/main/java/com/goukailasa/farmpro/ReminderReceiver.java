package com.goukailasa.farmpro;

import android.app.AlarmManager;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Build;
import java.util.Calendar;

public class ReminderReceiver extends BroadcastReceiver {
    static final String CH = "daily_entry";
    static final String ACTION = "com.goukailasa.farmpro.REMIND";

    static void schedule(Context ctx, int h, int m, boolean on) {
        SharedPreferences p = ctx.getSharedPreferences("gk", Context.MODE_PRIVATE);
        p.edit().putInt("h", h).putInt("m", m).putBoolean("on", on).apply();
        AlarmManager am = (AlarmManager) ctx.getSystemService(Context.ALARM_SERVICE);
        Intent i = new Intent(ctx, ReminderReceiver.class).setAction(ACTION);
        PendingIntent pi = PendingIntent.getBroadcast(ctx, 7, i, PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE);
        if (am == null) return;
        am.cancel(pi);
        if (!on) return;
        Calendar c = Calendar.getInstance();
        c.set(Calendar.HOUR_OF_DAY, h);
        c.set(Calendar.MINUTE, m);
        c.set(Calendar.SECOND, 0);
        if (c.getTimeInMillis() <= System.currentTimeMillis()) c.add(Calendar.DAY_OF_YEAR, 1);
        am.setInexactRepeating(AlarmManager.RTC_WAKEUP, c.getTimeInMillis(), AlarmManager.INTERVAL_DAY, pi);
    }

    @Override
    public void onReceive(Context ctx, Intent intent) {
        String a = intent.getAction();
        SharedPreferences p = ctx.getSharedPreferences("gk", Context.MODE_PRIVATE);
        if (Intent.ACTION_BOOT_COMPLETED.equals(a)) {
            if (p.contains("h")) schedule(ctx, p.getInt("h", 20), p.getInt("m", 0), p.getBoolean("on", true));
            return;
        }
        if (!ACTION.equals(a)) return;
        NotificationManager nm = (NotificationManager) ctx.getSystemService(Context.NOTIFICATION_SERVICE);
        if (nm == null) return;
        if (Build.VERSION.SDK_INT >= 26) {
            nm.createNotificationChannel(new NotificationChannel(CH, "Daily entry reminder", NotificationManager.IMPORTANCE_DEFAULT));
        }
        Intent open = new Intent(ctx, MainActivity.class).putExtra("entry", true).addFlags(Intent.FLAG_ACTIVITY_SINGLE_TOP | Intent.FLAG_ACTIVITY_CLEAR_TOP);
        PendingIntent pi = PendingIntent.getActivity(ctx, 8, open, PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE);
        Notification.Builder b = Build.VERSION.SDK_INT >= 26 ? new Notification.Builder(ctx, CH) : new Notification.Builder(ctx);
        b.setSmallIcon(R.drawable.ic_stat)
         .setContentTitle("GauKailasa: today's entry")
         .setContentText("Add today's milk, feed bags, labour, power and water to see today's profit.")
         .setStyle(new Notification.BigTextStyle().bigText("Add today's milk, feed bags, labour, electricity and water. It takes 2 minutes and shows today's profit or loss."))
         .setContentIntent(pi)
         .setAutoCancel(true);
        nm.notify(101, b.build());
    }
}
