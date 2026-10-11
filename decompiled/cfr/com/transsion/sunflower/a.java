/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.sunflower;

import android.app.AlarmManager;
import android.os.Handler;

public abstract class a {
    public static /* bridge */ /* synthetic */ void a(AlarmManager alarmManager, int n8, long l8, String string2, AlarmManager.OnAlarmListener onAlarmListener, Handler handler) {
        alarmManager.set(n8, l8, string2, onAlarmListener, handler);
    }
}

