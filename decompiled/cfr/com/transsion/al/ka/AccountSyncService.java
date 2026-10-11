/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.al.ka;

import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import com.transsion.al.ka.AccountSyncService$a;

public class AccountSyncService
extends Service {
    private static final String TAG = "AccountSyncService";
    private AccountSyncService$a mThreadSyncAdapter;

    public IBinder onBind(Intent intent) {
        return this.mThreadSyncAdapter.getSyncAdapterBinder();
    }

    public void onCreate() {
        AccountSyncService$a accountSyncService$a;
        super.onCreate();
        Context context = ((Context)this).getApplicationContext();
        this.mThreadSyncAdapter = accountSyncService$a = new AccountSyncService$a(this, context, true);
    }
}

