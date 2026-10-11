package com.transsnet.downloader.core;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import android.util.Log;
import android.widget.Toast;

/* compiled from: source */
public class ForegroundService extends Service {

    /* renamed from: a  reason: collision with root package name */
    private static final String f70694a = "ForegroundService";

    /* renamed from: b  reason: collision with root package name */
    static boolean f70695b;

    public IBinder onBind(Intent intent) {
        Log.e(f70694a, "onBind");
        return null;
    }

    public void onCreate() {
        super.onCreate();
        Log.e(f70694a, "onCreate");
    }

    public void onDestroy() {
        Log.e(f70694a, "onDestroy");
        f70695b = false;
        stopForeground(true);
        super.onDestroy();
    }

    public int onStartCommand(Intent intent, int i11, int i12) {
        Log.e(f70694a, "onStartCommand");
        f70695b = true;
        try {
            Toast.makeText(this, intent.getStringExtra("Foreground"), 0).show();
        } catch (Throwable unused) {
        }
        return super.onStartCommand(intent, i11, i12);
    }
}
