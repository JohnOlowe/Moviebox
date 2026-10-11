/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.commercialization.pslink;

import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.Intent;
import android.content.IntentFilter;

public abstract class c {
    public static /* bridge */ /* synthetic */ Intent a(Application application, BroadcastReceiver broadcastReceiver, IntentFilter intentFilter, int n8) {
        return application.registerReceiver(broadcastReceiver, intentFilter, n8);
    }
}

