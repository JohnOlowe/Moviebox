/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.base.locale;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.transsion.shorttv_pugc.base.locale.d;
import kotlin.jvm.internal.Intrinsics;

public final class LocaleChangedHelper$registerLocalChangeReceiver$2
extends BroadcastReceiver {
    LocaleChangedHelper$registerLocalChangeReceiver$2() {
    }

    public void onReceive(Context object, Intent intent) {
        Intrinsics.h(object, "context");
        Intrinsics.h(intent, "intent");
        object = intent.getStringExtra("key.string.language");
        d.f.e().j((String)object);
    }
}

