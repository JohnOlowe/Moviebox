/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.tv;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.transsion.home.tv.TVChannelHomeViewModel;
import kotlin.jvm.internal.Intrinsics;
import lg.a;
import rl.e;

public final class TVChannelHomeViewModel$localeChangedReceiver$1
extends BroadcastReceiver {
    final /* synthetic */ TVChannelHomeViewModel a;

    TVChannelHomeViewModel$localeChangedReceiver$1(TVChannelHomeViewModel tVChannelHomeViewModel) {
        this.a = tVChannelHomeViewModel;
    }

    public void onReceive(Context context, Intent intent) {
        Intrinsics.h(context, "context");
        Intrinsics.h(intent, "intent");
        e.a.b().remove("default_tv_country");
        this.a.q().n(null);
        lg.a.a.c("TVChannelHomeViewModel", "locale changed, clear cached tv country", false);
    }
}

