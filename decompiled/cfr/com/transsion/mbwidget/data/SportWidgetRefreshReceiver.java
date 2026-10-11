/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.mbwidget.data;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.transsion.mbwidget.data.SportWidgetRefreshReceiver$a;
import com.transsion.mbwidget.data.SportWidgetRefreshReceiver$onReceive$1;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.l2;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.y0;
import kotlinx.coroutines.z;

public final class SportWidgetRefreshReceiver
extends BroadcastReceiver {
    public static final SportWidgetRefreshReceiver$a a;

    static {
        SportWidgetRefreshReceiver$a sportWidgetRefreshReceiver$a;
        a = sportWidgetRefreshReceiver$a = new SportWidgetRefreshReceiver$a(null);
    }

    public void onReceive(Context context, Intent object) {
        Intrinsics.h(context, "context");
        Intrinsics.h(object, "intent");
        Object object2 = "com.transsion.mbwidget.ACTION_MATCH_REFRESH";
        object = ((Intent)object).getAction();
        boolean bl = Intrinsics.c(object2, object);
        if (!bl) {
            return;
        }
        object = this.goAsync();
        context = context.getApplicationContext();
        object2 = y0.b();
        z z8 = l2.b(null, 1, null);
        n0 n02 = o0.a(((AbstractCoroutineContextElement)object2).plus(z8));
        SportWidgetRefreshReceiver$onReceive$1 sportWidgetRefreshReceiver$onReceive$1 = new SportWidgetRefreshReceiver$onReceive$1(context, (BroadcastReceiver.PendingResult)object, null);
        i.d(n02, null, null, sportWidgetRefreshReceiver$onReceive$1, 3, null);
    }
}

