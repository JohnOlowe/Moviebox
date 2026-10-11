/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.core;

import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import android.util.Log;
import android.widget.Toast;

public class ForegroundService
extends Service {
    private static final String a = "ForegroundService";
    static boolean b;

    public IBinder onBind(Intent intent) {
        Log.e(a, "onBind");
        return null;
    }

    public void onCreate() {
        super.onCreate();
        Log.e(a, "onCreate");
    }

    public void onDestroy() {
        Log.e(a, "onDestroy");
        b = false;
        this.stopForeground(true);
        super.onDestroy();
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public int onStartCommand(Intent intent, int n8, int n9) {
        boolean bl;
        Log.e(a, "onStartCommand");
        b = bl = true;
        Object object = intent.getStringExtra("Foreground");
        try {
            object = Toast.makeText((Context)this, (CharSequence)object, 0);
        }
        catch (Throwable throwable) {
            return super.onStartCommand(intent, n8, n9);
        }
        ((Toast)object).show();
        return super.onStartCommand(intent, n8, n9);
    }
}

