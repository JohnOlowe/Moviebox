/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.player.mediasession;

import android.app.Application;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Parcelable;
import com.blankj.utilcode.util.Utils;
import com.transsion.commercialization.pslink.c;
import com.transsion.player.mediasession.MusicNotificationBroadcastReceiver;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class MusicNotificationBroadcastReceiver$a {
    private MusicNotificationBroadcastReceiver$a() {
    }

    public /* synthetic */ MusicNotificationBroadcastReceiver$a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public final PendingIntent a() {
        Application application = Utils.a();
        Parcelable parcelable = new Intent(application, MusicNotificationBroadcastReceiver.class);
        parcelable.setAction("com.transsion.player.mediasession.NotificationUtil.DeleteIntent");
        parcelable = PendingIntent.getBroadcast(Utils.a(), 0, parcelable, 0xC000000);
        Intrinsics.e(parcelable);
        return parcelable;
    }

    public final void b() {
        MusicNotificationBroadcastReceiver musicNotificationBroadcastReceiver = new MusicNotificationBroadcastReceiver();
        Object object = "com.transsion.player.mediasession.NotificationUtil.DeleteIntent";
        IntentFilter intentFilter = new IntentFilter((String)object);
        int n8 = Build.VERSION.SDK_INT;
        int n9 = 33;
        if (n8 >= n9) {
            object = Utils.a();
            n9 = 4;
            c.a((Application)object, musicNotificationBroadcastReceiver, intentFilter, n9);
        } else {
            object = Utils.a();
            ((Context)object).registerReceiver(musicNotificationBroadcastReceiver, intentFilter);
        }
    }
}

