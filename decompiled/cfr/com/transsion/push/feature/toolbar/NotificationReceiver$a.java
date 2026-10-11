/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.push.feature.toolbar;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.IntentFilter;
import android.os.Build;
import com.bytedance.sdk.openadsdk.core.settings.a;
import com.transsion.push.feature.toolbar.NotificationReceiver;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import lg.a$a;

public final class NotificationReceiver$a {
    private NotificationReceiver$a() {
    }

    public /* synthetic */ NotificationReceiver$a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public final void a(Context context) {
        Intrinsics.h(context, "context");
        Object object = lg.a.a;
        int n8 = 4;
        String string2 = "NotificationReceiver";
        String string3 = "NotificationReceiver register";
        a$a.f((a$a)object, string2, string3, false, n8, null);
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.SCREEN_ON");
        intentFilter.addAction("android.intent.action.SCREEN_OFF");
        intentFilter.addAction("android.intent.action.ACTION_POWER_CONNECTED");
        intentFilter.addAction("android.intent.action.ACTION_POWER_DISCONNECTED");
        object = "android.intent.action.USER_PRESENT";
        intentFilter.addAction((String)object);
        int n9 = Build.VERSION.SDK_INT;
        int n10 = 24;
        if (n9 >= n10) {
            string2 = "android.intent.action.USER_UNLOCKED";
            intentFilter.addAction(string2);
        }
        if (n9 >= (n10 = 33)) {
            object = new NotificationReceiver();
            n10 = 2;
            a.a(context, (BroadcastReceiver)object, intentFilter, n10);
        } else {
            object = new NotificationReceiver();
            context.registerReceiver((BroadcastReceiver)object, intentFilter);
        }
    }
}

